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
import static org.tquadrat.foundation.lang.Objects.requireValidNonNullArgument;
import static org.tquadrat.foundation.value.Speed.Unit.FEET_PER_SECOND;
import static org.tquadrat.foundation.value.Speed.Unit.KILOMETER_PER_HOUR;
import static org.tquadrat.foundation.value.Speed.Unit.KNOT;
import static org.tquadrat.foundation.value.Speed.Unit.MILE_PER_HOUR;
import static org.tquadrat.foundation.value.Time.Unit.SECOND;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.CommonConstants;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;

/**
 *  <p>{@summary A value class for accelerations.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.18
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.18" )
public final class Acceleration extends ValueBase<Acceleration.Unit,Acceleration>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of acceleration units.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.18
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.18" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary One meter per square second.}</p>
         */
        METER_PER_SQUARE_SECOND( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "m/s^2", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "m/s²"; }
        },

        /**
         *  <p>{@summary The average Earth acceleration.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        G( CommonConstants.STANDARD_G.setScale( VALUE_SCALE, ROUNDING_MODE ), "G",1 ),

        /**
         *  <p>{@summary A Gal.} This is mainly used in geophysics and
         *  gravimetric.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" ) GAL( new BigDecimal( "0.01" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Gal", 1 ),

        /**
         *  <p>{@summary A cm per square second.} Same as
         *  {@link #GAL}</p>
         */
        CENTIMETER_PER_SQUARE_SECOND( GAL.factor(), "cm/s^2", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "cm/s²"; }
        },

        /**
         *  <p>{@summary A milli Gal).}</p>
         */
        MILLI_GAL( GAL.factor().divide( BigDecimal.valueOf( 1_000 ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mGal", 0 ),

        /**
         *  <p>{@summary A micro Gal).}</p>
         */
        MICRO_GAL( MILLI_GAL.factor().divide( BigDecimal.valueOf( 1_000 ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "µGal", 0 ),

        /**
         *  <p>{@summary A kilometer per hour per second.}</p>
         */
        KILOMETER_PER_HOUR_PER_SECOND( KILOMETER_PER_HOUR.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "(km/h)/s", 1 ),

        /**
         *  <p>{@summary A foot per square second}.</p>
         */
        FEET_PER_SQUARE_SECOND( FEET_PER_SECOND.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ft/s^2", 1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "ft/s²"; }
        },

        /**
         *  <p>{@summary A mile per hour per second.}</p>
         */
        MPH_PER_SECOND( MILE_PER_HOUR.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mph/s", 1 ),

        /**
         *  <p>{@summary A knot per second.}</p>
         */
        KNOT_PER_SECOND( KNOT.factor().divide( SECOND.factor(), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kn/s", 1 );

            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The factor.}</p>
         */
        private final BigDecimal m_Factor;

        /**
         *  <p>{@summary The default precision.}</p>
         */
        private final int m_Precision;

        /**
         *  <p>{@summary The unit string.}</p>
         */
        private final String m_UnitSymbol;

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>
         *
         *  @param  factor  The factor.
         *  @param  unitSymbol    The unit symbol String.
         *  @param  precision   The default precision.
         */
        private Unit( final BigDecimal factor, final String unitSymbol, final int precision )
        {
            m_Factor = factor.stripTrailingZeros();
            m_UnitSymbol = unitSymbol;
            m_Precision = precision;
        }   //  Unit()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        @SuppressWarnings( "unchecked" )
        public final Unit baseUnit() { return METER_PER_SQUARE_SECOND; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@class} instance for the given unit
         *  symbol.}</p>
         *
         *  @param  unitSymbol  The unit symbol.
         *  @return The respective instance.
         *  @throws IllegalArgumentException    The given unit is unknown.
         */
        public static final Unit forUnit( final String unitSymbol ) throws IllegalArgumentException
        {
            requireNotEmptyArgument( unitSymbol, "unitSymbol" );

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
        public final int getPrecision() { return m_Precision; }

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
     *  <p>{@summary The standard Earth acceleration (1&nbsp;G):
     *  9.80665&nbsp;m/s².}</p>
     */
    public static final Acceleration STANDARD_G = new Acceleration( Unit.G, BigDecimal.ONE );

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
    private Acceleration( final Acceleration other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Acceleration()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Acceleration( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Acceleration()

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
    public Acceleration( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Acceleration()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Acceleration( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Acceleration()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Calculates the acceleration based on a starting and a
     *  terminal speed and the time required to accelerate from the starting to
     *  the terminal speed.}</p>
     *
     *  @param  dimension   The dimension for the returned acceleration.
     *  @param  startSpeed  The start speed.
     *  @param  terminalSpeed   The terminal speed.
     *  @param  requiredTime    The time that is need to read the terminal
     *      speed.
     *  @return The acceleration.
     */
    public static final Acceleration calcAcceleration( final Unit dimension, final Speed startSpeed, final Speed terminalSpeed, final Time requiredTime )
    {
        final var deltaSpeed = requireNonNullArgument( terminalSpeed, "terminalSpeed" ).baseValue()
            .subtract( requireNonNullArgument( startSpeed, "startSpeed" ).baseValue(), CALCULATION_MATH_CONTEXT );
        final var acceleration = deltaSpeed.divide( requireValidNonNullArgument( requiredTime, "requiredTime", v -> v.signum() > 0 ).baseValue(), CALCULATION_MATH_CONTEXT );

        final var retValue = new Acceleration( requireNonNullArgument( dimension, "dimension" ).baseUnit(), acceleration )
            .setUnit( dimension );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  calcAcceleration()

    /**
     *  <p>{@summary Calculates the time that is needed to reach the terminal
     *  speed with a given acceleration.}</p>
     *  <p>The method can be used to calculate the time to stop from the given
     *  start speed if the terminal speed is set to 0.</p>
     *
     *  @param  dimension   The unit for the time.
     *  @param  startSpeed  The start speed.
     *  @param  terminalSpeed   The terminal speed.
     *  @param  acceleration    The acceleration rate.
     *  @return The time that is needed to the reach the terminal speed.
     */
    public static final Time calcAccelerationTime( final Time.Unit dimension, final Speed startSpeed, final Speed terminalSpeed, final Acceleration acceleration )
    {
        final var deltaSpeed = requireNonNullArgument( terminalSpeed, "terminalSpeed" ).baseValue()
            .subtract( requireNonNullArgument( startSpeed, "startSpeed" ).baseValue(), CALCULATION_MATH_CONTEXT );
        final var time = deltaSpeed.divide( requireValidNonNullArgument( acceleration, "acceleration", v -> v.signum() != 0 ).baseValue(), CALCULATION_MATH_CONTEXT ).abs();

        final var retValue = new Time( requireNonNullArgument( dimension, "dimension" ).baseUnit(), time )
            .setUnit( dimension );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  calcAccelerationTime()

    /**
     *  <p>{@summary Calculates the &quot;braking distance&quot;.} This is the
     *  distance covered – starting from a given speed and undergoing constant
     *  deceleration (=&nbsp;&quot;negative acceleration&quot;) – until the
     *  speed reaches zero.</p>
     *
     *  @param  dimension   The dimension for the returned length.
     *  @param  startSpeed  The starting speed.
     *  @param  acceleration    The acceleration rate.
     *  @return The &quot;braking distance&quot;.
     */
    public static final Length calcBrakingDistance( final Length.Unit dimension, final Speed startSpeed, final Acceleration acceleration )
    {
        final var distance = requireNonNullArgument( startSpeed, "startSpeed" ).baseValue()
            .pow( 2, CALCULATION_MATH_CONTEXT )
            .divide(
                BigDecimal.TWO.multiply(
                    requireValidNonNullArgument( acceleration, "acceleration", v -> v.signum() != 0 ).baseValue(), CALCULATION_MATH_CONTEXT
                ), CALCULATION_MATH_CONTEXT
            ).abs();

        final var retValue = new Length( requireNonNullArgument( dimension, "dimension" ).baseUnit(), distance )
            .setUnit( dimension );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  calcBrakingDistance()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Acceleration clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Acceleration

/*
 *  End of File
 */