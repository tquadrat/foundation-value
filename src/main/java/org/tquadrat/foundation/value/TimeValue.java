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
import static java.util.FormattableFlags.ALTERNATE;
import static java.util.FormattableFlags.LEFT_JUSTIFY;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.util.DateTimeUtils.translatePeriodToDuration;
import static org.tquadrat.foundation.util.StringUtils.padLeft;
import static org.tquadrat.foundation.util.StringUtils.padRight;
import static org.tquadrat.foundation.value.Time.DAY;
import static org.tquadrat.foundation.value.Time.HOUR;
import static org.tquadrat.foundation.value.Time.MINUTE;
import static org.tquadrat.foundation.value.Time.NANOSECOND;
import static org.tquadrat.foundation.value.Time.WEEK;
import static org.tquadrat.foundation.value.Time.YEAR;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Formatter;
import java.util.concurrent.TimeUnit;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionedValue;
import org.tquadrat.foundation.lang.value.ValueBase;

/**
 *  <p>{@summary A value class for <i>times</i>, what means <i>periods of
 *  time</i> in this case, opposite to the time displayed on the
 *  wall-clock.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TimeValue.java 1334 2026-12-11 16:19:13Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "ClassWithTooManyConstructors" )
@ClassVersion( sourceVersion = "$Id: TimeValue.java 1334 2026-12-11 16:19:13Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public final class TimeValue extends ValueBase<Time,TimeValue>
{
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
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public TimeValue( final Time dimension, final BigDecimal value )
    {
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final TimeUnit dimension, final BigDecimal value )
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final ChronoUnit dimension, final BigDecimal value )
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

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
    public TimeValue( final Time dimension, final String value ) throws NumberFormatException
    {
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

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
    public TimeValue( final TimeUnit dimension, final String value ) throws NumberFormatException
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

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
    public TimeValue( final ChronoUnit dimension, final String value ) throws NumberFormatException
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> TimeValue( final Time dimension, final N value )
    {
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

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
    public <N extends Number> TimeValue( final TimeUnit dimension, final N value )
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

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
    public <N extends Number> TimeValue( final ChronoUnit dimension, final N value )
    {
        //noinspection unchecked
        super( Time.forUnit( dimension ), value, DEFAULT_VALIDATOR );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final Duration value )
    {
        //noinspection unchecked
        super( NANOSECOND, convertDurationToNanos( value ), DEFAULT_VALIDATOR );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public TimeValue( final Time dimension, final Duration value )
    {
        //noinspection unchecked
        super( NANOSECOND, convertDurationToNanos( value ), DEFAULT_VALIDATOR );
        setUnit( dimension );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final TimeUnit dimension, final Duration value )
    {
        this( Time.forUnit( dimension ), value );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final ChronoUnit dimension, final Duration value )
    {
        this( Time.forUnit( dimension ), value );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final Period value )
    {
        this( translatePeriodToDuration( value ) );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public TimeValue( final Time dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final TimeUnit dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  TimeValue()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public TimeValue( final ChronoUnit dimension, final Period value )
    {
        this( dimension, translatePeriodToDuration( value ) );
    }   //  TimeValue()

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
        final var totalNanos = convert( NANOSECOND );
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
    public final TimeValue clone()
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
        final var retValue = convert( Time.forUnit( requireNonNullArgument( unit, "unit" ) ) );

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
        final var retValue = convert( Time.forUnit( requireNonNullArgument( unit, "unit" ) ) );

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

            final var times = new Time[] {YEAR, WEEK, DAY, HOUR, MINUTE};
            var result = new BigDecimal [2];
            result [1] = baseValue();
            for( final var t : times )
            {
                result = result [1].divideAndRemainder( t.factor(), MATH_CONTEXT );
                if( result [0].longValue() > 0 )
                {
                    buffer.append( result [0].longValue() ).append( t.unitSymbol() ).append( ' ' );
                }
            }
            buffer.append( format( "%1.3fs", result [1] ) );

            final var string = width < buffer.length() ? buffer.toString() : leftJustified ? padRight( buffer, width ) : padLeft( buffer, width );

            /*
             * We do not use Formatter.out().append() because we do not know how to
             * handle the IOException that could be thrown from
             * Appendable.append(). Using Formatter.format() assumes that Formatter
             * knows ...
             */
            formatter.format( "%s", string );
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
    public final TimeValue sum( final TimeUnit unit, final DimensionedValue<Time> summand )
    {
        final var retValue = (TimeValue) sum( Time.forUnit( requireNonNullArgument( unit, "unit" ) ), summand );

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
    public final TimeValue sum( final ChronoUnit unit, final DimensionedValue<Time> summand )
    {
        final var retValue = (TimeValue) sum( Time.forUnit( requireNonNullArgument( unit, "unit" ) ), summand );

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
    public final TimeValue sum( final Duration summand )
    {
        final var retValue = (TimeValue) sum( new TimeValue( requireNonNullArgument( summand, "summand" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   // sum()
}
//  class TimeValue

/*
 *  End of File
 */