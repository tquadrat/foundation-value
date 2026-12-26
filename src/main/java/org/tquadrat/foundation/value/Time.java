/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.value;

import static java.lang.String.format;
import static java.math.BigDecimal.TEN;
import static java.util.Arrays.stream;
import static java.util.FormattableFlags.ALTERNATE;
import static java.util.FormattableFlags.LEFT_JUSTIFY;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.CommonConstants.TROPICAL_YEAR;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.util.DateTimeUtils.translatePeriodToDuration;
import static org.tquadrat.foundation.util.StringUtils.padLeft;
import static org.tquadrat.foundation.util.StringUtils.padRight;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalUnit;
import java.util.Formatter;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.CommonConstants;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.DimensionedValue;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Time.Unit;

/**
 *  <p>{@summary A value class for <i>times</i>, what means <i>periods of
 *  time</i> in this case, opposite to the time displayed on the
 *  wall-clock.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( {"ClassWithTooManyConstructors", "NewClassNamingConvention"} )
@ClassVersion( sourceVersion = "$Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Time extends ValueBase<Unit,Time>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary An implementation of
     *  {@link TemporalUnit},
     *  based on the settings for the
     *  {@link Unit}
     *  instance.}</p>
     *
     *  @param  duration    The duration for this temporal unit.
     *  @param  name    The name of this temporal unit.
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $
     *  @UMLGraph.link
     *  @since 0.25.17
     */
        @ClassVersion( sourceVersion = "$Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $" )
        @API( status = INTERNAL, since = "0.25.17" )
        private record TemporalUnitImpl( Duration duration, String name ) implements TemporalUnit
        {
            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>>
         *
         *  @param name The name of this temporal unit.
         *  @param unit The instance of
         *      {@link Time.Unit}
         *      that provides the length for this {@class}.
         */
        public TemporalUnitImpl( final String name, final Unit unit )
        {
            this( Duration.ofSeconds( unit.factor().longValue() ), name );
        }   //  TemporalUnitImpl()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @SuppressWarnings( "unchecked" )
        @Override
        public <R extends Temporal> R addTo( final R temporal, final long amount )
        {
            return (R) temporal.plus( amount, this );
        }   //  addTo()

        /**
         *  {@inheritDoc}
         */
        @Override
        public long between( final Temporal temporal1Inclusive, final Temporal temporal2Exclusive )
        {
            return temporal1Inclusive.until( temporal2Exclusive, this );
        }   //  between()

        /**
         *  {@inheritDoc}
         */
        @Override
        public final Duration getDuration() {return duration();}

        /**
         *  {@inheritDoc}
         */
        @Override
        public final boolean isDurationEstimated() {return true;}

        /**
         * {@inheritDoc}
         */
        @Override
        public final boolean isDateBased() {return false;}

        /**
         * {@inheritDoc}
         */
        @Override
        public final boolean isTimeBased() {return false;}

        /**
         * {@inheritDoc}
         */
        @Override
        public final String toString() {return name;}
    }
    //  record TemporalUnitImpl()

    /**
     *  <p>{@summary The various instances of time period units &hellip;}</p>
     *  <p>The instance of {@code Time} refers to the respective instances of
     *  {@link java.util.concurrent.TimeUnit}
     *  and
     *  {@link java.time.temporal.ChronoUnit}
     *  wherever possible.</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Time.java 1354 2026-12-20 16:10:30Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A nanosecond.}</p>
         */
        NANOSECOND( new BigDecimal( "1E-9" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ns", TimeUnit.NANOSECONDS, ChronoUnit.NANOS ),

        /**
         *  <p>{@summary A microsecond.}</p>
         */
        MICROSECOND( new BigDecimal( "1E-6" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "µs", TimeUnit.MICROSECONDS, ChronoUnit.MICROS ),

        /**
         *  <p>{@summary A millisecond.}</p>
         */
        MILLISECOND( new BigDecimal( "0.001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ms", TimeUnit.MILLISECONDS, ChronoUnit.MILLIS ),

        /**
         *  <p>{@summary A second.}</p>
         */
        SECOND( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "s", TimeUnit.SECONDS, ChronoUnit.SECONDS ),

        /**
         *  <p>{@summary A minute.}</p>
         */
        MINUTE( BigDecimal.valueOf( 60L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "min", TimeUnit.MINUTES, ChronoUnit.MINUTES ),

        /**
         *  <p>{@summary An hour.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        HOUR( BigDecimal.valueOf( 3_600L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "h", TimeUnit.HOURS, ChronoUnit.HOURS ),

        /**
         *  <p>{@summary Half a day.}</p>
         */
        HALF_DAY( BigDecimal.valueOf( 43_200L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "d/2", null, ChronoUnit.HALF_DAYS )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "½d"; }
        },

        /**
         *  <p>{@summary A day.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        DAY( BigDecimal.valueOf( 86_400L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "d", TimeUnit.DAYS, ChronoUnit.DAYS ),

        /**
         *  <p>{@summary A week (7 days).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        WEEK( BigDecimal.valueOf( 604800L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "w", null, ChronoUnit.WEEKS ),

        /**
         *  <p>{@summary A fortnight (2 weeks or 14 days).}</p>
         */
        FORTNIGHT( BigDecimal.valueOf( 1209600L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "fortnight", null, null )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            protected final TemporalUnit asTemporalUnit()
            {
                final var retValue = new TemporalUnitImpl( "Fortnights", this );

                //---* Done *------------------------------------------------------
                return retValue;
            }   //  asTemporalUnit
        },

        /**
         *  <p>{@summary A bank month.}</p>
         *  <p>This has a fixed length of exact 30 days.</p>
         */
        BANK_MONTH( BigDecimal.valueOf( 2592000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "month30", null, null )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            protected final TemporalUnit asTemporalUnit()
            {
                final var retValue = new TemporalUnitImpl( "BankMonths", this );

                //---* Done *------------------------------------------------------
                return retValue;
            }   //  asTemporalUnit
        },

        /**
         *  <p>{@summary A month.}</p>
         *  <p>This is the average month, calculated using the average year
         *  with 365.2425 days divided by 12.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        MONTH( BigDecimal.valueOf( 2629746L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "month", null, ChronoUnit.MONTHS ),

        /**
         *  <p>{@summary A bank year.}</p>
         *  <p>This has a fixed length of exact 360 days.</p>
         */
        BANK_YEAR( BigDecimal.valueOf( 31104000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "yr360", null, null )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            protected final TemporalUnit asTemporalUnit()
            {
                final var retValue = new TemporalUnitImpl( "BankYears", this );

                //---* Done *------------------------------------------------------
                return retValue;
            }   //  asTemporalUnit
        },

        /**
         *  <p>{@summary A tropical year, according to SI.}</p>
         *
         *  @see CommonConstants#TROPICAL_YEAR
         */
        @SuppressWarnings( "FieldNamingConvention" )
        YEAR( DAY.factor().multiply( TROPICAL_YEAR ).setScale( VALUE_SCALE, ROUNDING_MODE ), "yr", null, null )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            protected final TemporalUnit asTemporalUnit()
            {
                final var retValue = new TemporalUnitImpl( "TropicalYears", this );

                //---* Done *------------------------------------------------------
                return retValue;
            }   //  asTemporalUnit
        },

        /**
         *  <p>{@summary A year.}</p>
         *  <p>This is calculated as the average year with 365.2425 days.</p>
         *
         * @see ChronoUnit#YEARS
         */
        SIMPLE_YEAR( BigDecimal.valueOf( ChronoUnit.YEARS.getDuration().get( ChronoUnit.SECONDS ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "yrs", null, ChronoUnit.YEARS ),

        /**
         *  <p>{@summary A decade.}</p>
         *  <p>This is calculated as ten average years with 365.2425 days
         *  each.</p>
         *
         * @see ChronoUnit#DECADES
         */
        DECADE( BigDecimal.valueOf( ChronoUnit.DECADES.getDuration().get( ChronoUnit.SECONDS ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "decade", null, ChronoUnit.DECADES ),

        /**
         *  <p>{@summary A century.}</p>
         *  <p>This is calculated as one hundred average years with 365.2425
         *  days each.</p>
         *
         * @see ChronoUnit#CENTURIES
         */
        CENTURY( BigDecimal.valueOf( ChronoUnit.CENTURIES.getDuration().get( ChronoUnit.SECONDS ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "century", null, ChronoUnit.CENTURIES );

            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The factor.}</p>
         */
        private final BigDecimal m_Factor;

        /**
         *  <p>{@summary The unit symbol.}</p>
         */
        private final String m_UnitSymbol;

        /**
         *  <p>{@summary The time unit as used by the {@code java.time}
         *  package.}</p>
         */
        @SuppressWarnings( "OptionalUsedAsFieldOrParameterType" )
        private final Optional<TemporalUnit> m_TemporalUnit;

        /**
         *  <p>{@summary The time unit as used by the {@code java.util.concurrent}
         *  package.}</p>
         */
        private final TimeUnit m_TimeUnit;

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>>
         *
         *  @param  factor  The factor.
         *  @param  unitSymbol  The unit symbol.
         *  @param  timeUnit    The time unit as for the
         *      {@code java.util.concurrent} package; may be {@null}.
         *  @param  temporalUnit    The time unit as for the {@code java.time}
         *      package; may be {@null}.
         */
        private Unit( final BigDecimal factor, final String unitSymbol, final TimeUnit timeUnit, final TemporalUnit temporalUnit )
        {
            m_Factor = factor.stripTrailingZeros();
            m_UnitSymbol = unitSymbol;
            m_TimeUnit = timeUnit;
            m_TemporalUnit = Optional.ofNullable( temporalUnit );
        }   //  Time()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  <p>{@summary Returns this instance of {@code Time} as an instance
         *  of
         *  {@link TemporalUnit}.}</p>
         *
         *  @return {@code this} as {@code TemporalUnit}.
         */
        @SuppressWarnings( "static-method" )
        protected TemporalUnit asTemporalUnit() { return null; }

        /**
         *  {@inheritDoc}
         */
        @Override
        @SuppressWarnings( "unchecked" )
        public final Unit baseUnit() { return SECOND; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@code Time} instance for the given instance
         *  of
         *  {@link ChronoUnit}.}</p>
         *
         *  @param  unit    The unit.
         *  @return The respective instance.
         *  @throws IllegalArgumentException    The given unit is unknown.
         */
        public static final Unit forUnit( final ChronoUnit unit ) throws IllegalArgumentException
        {
            requireNonNullArgument( unit, "unit" );

            final var retValue = stream( values() )
                .filter( v -> v.getTemporalUnit() == unit )
                .findFirst()
                .orElseThrow( () -> new IllegalArgumentException( format( MSG_UnknownUnit, unit.name() ) ) );

            //---* Done *----------------------------------------------------------
            return retValue;
        }   //  forUnit()

        /**
         *  <p>{@summary Returns the {@code Time} instance for the given instance
         *  of
         *  {@link TemporalUnit}.}</p>
         *
         *  @param  unit    The unit.
         *  @return The respective instance.
         *  @throws IllegalArgumentException    The given unit is unknown.
         */
        public static final Unit forUnit( final TemporalUnit unit ) throws IllegalArgumentException
        {
            requireNonNullArgument( unit, "unit" );

            final var retValue = stream( values() )
                .filter( v -> v.getTemporalUnit() == unit )
                .findFirst()
                .orElseThrow( () -> new IllegalArgumentException( format( MSG_UnknownUnit, unit.toString() ) ) );

            //---* Done *----------------------------------------------------------
            return retValue;
        }   //  forUnit()

        /**
         *  <p>{@summary Returns the {@code Time} instance for the given instance
         *  of
         *  {@link TimeUnit}.}</p>
         *
         *  @param  unit    The unit.
         *  @return The respective instance.
         *  @throws IllegalArgumentException    The given unit is unknown.
         */
        public static final Unit forUnit( final TimeUnit unit ) throws IllegalArgumentException
        {
            requireNonNullArgument( unit, "unit" );

            final var retValue = stream( values() )
                .filter( v -> v.getTimeUnit() == unit )
                .findFirst()
                .orElseThrow( () -> new IllegalArgumentException( format( MSG_UnknownUnit, unit.name() ) ) );

            //---* Done *----------------------------------------------------------
            return retValue;
        }   //  forUnit()

        /**
         *  <p>{@summary Returns the {@code Time} instance for the given
         *  unit.}</p>
         *
         *  @param  unitSymbol  The unit symbol.
         *  @return The respective instance.
         *  @throws IllegalArgumentException    The given unit is unknown.
         */
        public static final Unit forUnit( final String unitSymbol ) throws IllegalArgumentException
        {
            requireNotEmptyArgument( unitSymbol, "unit" );

            final var retValue = stream( values() )
                .filter( v -> v.unitSymbol().equals( unitSymbol ) )
                .findFirst()
                .orElseThrow( () -> new IllegalArgumentException( format( MSG_UnknownUnit, unitSymbol ) ) );

            //---* Done *----------------------------------------------------------
            return retValue;
        }   //  forUnit()

        /**
         *  <p>{@summary Returns the correspondent
         *  {@link TemporalUnit}
         *  for this instance, as used by the {@code java.time}
         *  package.} Because  we define here more units as in that package, the
         *  return value may be {@null}.</p>
         *
         *  @return The corresponding temporal unit instance, or {@null} if
         *      there is no corresponding time unit.
         */
        @SuppressWarnings( "PublicMethodNotExposedInInterface" )
        public final TemporalUnit getTemporalUnit() { return m_TemporalUnit.orElse( asTemporalUnit() ); }

        /**
         *  <p>{@summary Returns the correspondent
         *  {@link TimeUnit}
         *  for this instance, as used by the {@code java.util.concurrent}
         *  package.} Because  we define here more units as in that package, the
         *  return value may be {@null}.</p>
         *
         *  @return The corresponding time unit instance, or {@null} if
         *      there is no corresponding time unit.
         */
        @SuppressWarnings( "PublicMethodNotExposedInInterface" )
        public final TimeUnit getTimeUnit() { return m_TimeUnit; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final String unitSymbol() { return m_UnitSymbol; }
    }
    //  enum Time

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class:
     *  {@value}.}</p>
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = 1729884766468723788L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  other   The other instance that will be copied.
     *  @param  dimension   The dimension.
     */
    @SuppressWarnings( "unused" )
    private Time( final Time other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Time( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, null );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final TimeUnit dimension, final BigDecimal value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final ChronoUnit dimension, final BigDecimal value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     */
    public Time( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, null );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final TimeUnit dimension, final String value ) throws NumberFormatException
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final ChronoUnit dimension, final String value ) throws NumberFormatException
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Time( final Unit dimension, final N value )
    {
        super( dimension, value, null );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public <N extends Number> Time( final TimeUnit dimension, final N value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public <N extends Number> Time( final ChronoUnit dimension, final N value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final Duration value )
    {
        this( Unit.NANOSECOND, convertDurationToNanos( value ) );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Time( final Unit dimension, final Duration value )
    {
        this( requireNonNullArgument( dimension, "dimension" ), dimension.fromBase().apply( convertDurationToNanos( value ) ) );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final TimeUnit dimension, final Duration value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final ChronoUnit dimension, final Duration value )
    {
        this( Unit.forUnit( dimension ), value );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final Period value )
    {
        this( translatePeriodToDuration( value ) );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Time( final Unit dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final TimeUnit dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  Time()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Time( final ChronoUnit dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  Time()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns this instance of {@code TimeValue} as an instance
     *  of
     *  {@link Duration}.}</p>
     *
     *  @return The duration that corresponds to this time value.
     */
    public final Duration asDuration()
    {
        final var billion = new BigDecimal( "1E+9" );
        final var totalNanos = convert( Unit.NANOSECOND );
        final var seconds = totalNanos.divideToIntegralValue( billion )
            .longValue();
        final var remainingNanos = totalNanos.remainder( billion )
            .longValue();
        final var retValue = Duration.ofSeconds( seconds, remainingNanos );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  asDuration()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Time clone()
    {
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()

    /**
     *  <p>{@summary Converts this value to the given unit and returns the
     *  numerical value.}</p>
     *
     *  @param  unit    The unit.
     *  @return The numerical value of this instance, based on the provided
     *      unit.
     *
     *  @see #baseValue()
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public final BigDecimal convert( final ChronoUnit unit )
    {
        final var retValue = convert( Unit.forUnit( requireNonNullArgument( unit, "unit" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  <p>{@summary Converts this value to the given unit and returns the
     *  numerical value.}</p>
     *
     *  @param  unit    The unit.
     *  @return The numerical value of this instance, based on the provided
     *      unit.
     *
     *  @see #baseValue()
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public final BigDecimal convert( final TimeUnit unit )
    {
        final var retValue = convert( Unit.forUnit( requireNonNullArgument( unit, "unit" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  <p>{@summary Converts the given instance of
     *  {@link Duration}
     *  to nanoseconds.}</p>
     *
     *  @param  duration    The duration.
     *  @return The nanoseconds value,
     */
    private static final BigDecimal convertDurationToNanos( final Duration duration )
    {
        final var retValue = new BigDecimal( requireNonNullArgument( duration, "duration" ).getSeconds() )
            .multiply( new BigDecimal( "1E+9" ) )
            .add( new BigDecimal( duration.getNano() ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convertDurationToNanos()

    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "ProhibitedExceptionThrown" )
    @Override
    public final void formatTo( final Formatter formatter, final int flags, final int width, final int precision )
    {
        if( isNull( formatter ) ) throw new NullPointerException( "formatter is null" );

        if( (flags & ALTERNATE) == ALTERNATE )
        {
            final var leftJustified = (flags & LEFT_JUSTIFY) == LEFT_JUSTIFY;

            final var buffer = new StringBuilder();

            final var times = new Unit[] {Unit.YEAR, Unit.WEEK, Unit.DAY, Unit.HOUR, Unit.MINUTE};
            var result = new BigDecimal [2];
            result [1] = baseValue();
            for( final var t : times )
            {
                result = result [1].divideAndRemainder( t.factor(), CALCULATION_MATH_CONTEXT );
                if( result [0].longValue() > 0 )
                {
                    buffer.append( result [0].longValue() ).append( t.unitSymbol() ).append( ' ' );
                }
            }
            buffer.append( format( "%1.3fs", result [1] ) );

            final var s = width < buffer.length() ? buffer.toString() : leftJustified ? padRight( buffer, width ) : padLeft( buffer, width );

            /*
             * We do not use Formatter.out().append() because we do not know how to
             * handle the IOException that could be thrown from
             * Appendable.append(). Using Formatter.format() assumes that Formatter
             * knows ...
             */
            formatter.format( "%s", s );
        }
        else
        {
            super.formatTo( formatter, flags, width, precision );
        }
    }   //  formatTo()

    /**
     *  <p>{@summary Creates a new instance with the sum of this and the given
     *  value, and returns that.}</p>
     *
     *  @param  unit    The unit for the new instance.
     *  @param  summand The value to add.
     *  @return The instance with the sum.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public final Time sum( final TimeUnit unit, final DimensionedValue<Unit> summand )
    {
        final var retValue = (Time) sum( Unit.forUnit( requireNonNullArgument( unit, "unit" ) ), summand );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  sum()

    /**
     *  <p>{@summary Creates a new instance with the sum of this and the given
     *  value, and returns that.}</p>
     *
     *  @param  unit    The unit for the new instance.
     *  @param  summand The value to add.
     *  @return The instance with the sum.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public final Time sum( final ChronoUnit unit, final DimensionedValue<Unit> summand )
    {
        final var retValue = (Time) sum( Unit.forUnit( requireNonNullArgument( unit, "unit" ) ), summand );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  sum()

    /**
     *  <p>{@summary Creates a new instance with the sum of this and the given
     *  value, and returns that. The unit for the new instance is that of this
     *  instance.}</p>
     *
     *  @param  summand The value to add.
     *  @return The instance with the sum.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public final Time sum( final Duration summand )
    {
        final var retValue = (Time) sum( new Time( requireNonNullArgument( summand, "summand" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   // sum()
}
//  class TimeValue

/*
 *  End of File
 */