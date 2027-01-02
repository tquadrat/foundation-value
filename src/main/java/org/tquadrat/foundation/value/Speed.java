/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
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
import static java.util.Arrays.stream;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.value.Length.Unit.FOOT;
import static org.tquadrat.foundation.value.Length.Unit.KILOMETER;
import static org.tquadrat.foundation.value.Length.Unit.MILE;
import static org.tquadrat.foundation.value.Length.Unit.NAUTICAL_MILE;
import static org.tquadrat.foundation.value.Length.Unit.ÅNGSTRÖM;
import static org.tquadrat.foundation.value.Speed.Unit.METER_PER_SECOND;
import static org.tquadrat.foundation.value.Time.Unit.HOUR;
import static org.tquadrat.foundation.value.Time.Unit.SECOND;
import static org.tquadrat.foundation.value.Time.Unit.WEEK;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.CommonConstants;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Speed.Unit;

/**
 *  <p>{@summary A value class for speeds.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Speed extends ValueBase<Unit,Speed>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of speed &hellip;}</p>
     *  <p>Because speed is distance per time, the values for
     *  {@link #factor()}
     *  are calculated based on the values from
     *  {@link Length.Unit#factor()}
     *  and
     *  {@link Time.Unit#factor()}.</p>
     *  <p>Speed is a scalar dimension, it does not allow negative values. If
     *  you want to use the vectorial dimension, it would be
     *  {@link Velocity}.</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary &#x00C5;ngström per Week.} This is by far not a useful
         *  unit for speed, but it is the implementation of a famous instance
         *  of Murphy's Laws:</p>
         *  <cite>&quot;Units are always provided in the most impractical form,
         *  e.g. a speed as &#x00C5;ngström per Week.&quot;</cite>
         */
        @SuppressWarnings( {"NonAsciiCharacters", "FieldNamingConvention"} )
        ÅNGSTRÖM_PER_WEEK( ÅNGSTRÖM.factor().divide( WEEK.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Å/w" ),

        /**
         *  <p>{@summary Feet per second.}</p>
         */
        FEET_PER_SECOND( FOOT.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "fps" ),

        /**
         *  <p>{@summary Knot (nautical mile per hour).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        KNOT( NAUTICAL_MILE.factor().divide( HOUR.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kn" ),

        /**
         *  <p>{@summary Kilometer per hour.}</p>
         */
        KILOMETER_PER_HOUR( KILOMETER.factor().divide( HOUR.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "km/h" ),

        /**
         *  <p>{@summary Kilometer per second.}</p>
         */
        KILOMETER_PER_SECOND( KILOMETER.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "km/s" ),

        /**
         *  <p>{@summary Meter per second.}</p>
         */
        METER_PER_SECOND( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "m/s" ),

        /**
         *  <p>{@summary Miles per hour.}</p>
         */
        MILE_PER_HOUR( MILE.factor().divide( HOUR.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mph" );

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

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>
         *
         *  @param  factor  The factor.
         *  @param  unitSymbol  The unit symbol.
         */
        private Unit( final BigDecimal factor, final String unitSymbol )
        {
            m_Factor = factor.stripTrailingZeros();
            m_UnitSymbol = unitSymbol;
        }   //  Speed()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        @SuppressWarnings( "unchecked" )
        public final Unit baseUnit() { return METER_PER_SECOND; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@code Speed} instance for the given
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

            //---* Done *------------------------------------------------------
            return retValue;
        }   //  forUnit()

        /**
         *  {@inheritDoc}
         */
        @Override
        public final String unitSymbol() { return m_UnitSymbol; }
    }
    //  enum Unit

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The speed of light}</p>
     */
    public static final Speed SPEED_OF_LIGHT = new Speed( Unit.KILOMETER_PER_SECOND, CommonConstants.SPEED_OF_LIGHT );

    /**
     *  <p>{@summary The validator for speeds.}</p>
     *  <p>A speed may not be less than 0.</p>
     *
     *  @since 0.25.18
     */
    @API( status = STABLE, since = "0.25.18" )
    private static final BiPredicate<Speed.Unit, BigDecimal> SPEED_VALIDATOR = ( _, value) -> !(value.signum() < 0);

    /**
     *  <p>{@summary Zero speed.}</p>
     *
     *  @since 0.25.18
     */
    @API( status = STABLE, since = "0.25.18" )
    public static final Speed ZERO_SPEED = new Speed( METER_PER_SECOND, BigDecimal.ZERO );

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
    private Speed( final Speed other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Speed()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Speed( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, SPEED_VALIDATOR );
    }   //  SpeedValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     */
    public Speed( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, SPEED_VALIDATOR );
    }   //  SpeedValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Speed( final Unit dimension, final N value )
    {
        super( dimension, value, SPEED_VALIDATOR );
    }   //  SpeedValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  distance    The travelled distance.
     *  @param  time    The time for travelling the given distance.
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    public Speed( final Unit dimension, final Length distance, final Time time )
    {
        super( dimension, requireNonNullArgument( distance, "distance" ).baseValue().divide( requireNonNullArgument( time, "time" ).baseValue(), CALCULATION_MATH_CONTEXT ), SPEED_VALIDATOR );
    }   //  SpeedValue()

    /**
     *  <p>{@summary Converts the given
     *  {@linkplain Velocity velocity}
     *  to a speed.}</p>
     *
     *  @param  velocity    The velocity.
     *
     *  @since 0.25.18
     */
    @API( status = STABLE, since = "0.25.18" )
    public Speed( final Velocity velocity )
    {
        this( requireNonNullArgument( velocity, "velocity" ).getUnit(), velocity.value().abs() );
    }   //  Speed()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Speed clone()
    {
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Speed

/*
 *  End of File
 */