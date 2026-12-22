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
import static java.util.Arrays.stream;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.value.Energy.Unit.BTU;
import static org.tquadrat.foundation.value.Energy.Unit.CALORIE;
import static org.tquadrat.foundation.value.Energy.Unit.ERG;
import static org.tquadrat.foundation.value.Energy.Unit.KILOCALORIE;
import static org.tquadrat.foundation.value.Time.Unit.HOUR;
import static org.tquadrat.foundation.value.Time.Unit.SECOND;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Power.Unit;

/**
 *  <p>{@summary A value class for Powers.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Power.java 1355 2026-12-21 23:51:14Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Power.java 1355 2026-12-21 23:51:14Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Power extends ValueBase<Unit,Power>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of power units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Power.java 1355 2026-12-21 23:51:14Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Power.java 1355 2026-12-21 23:51:14Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary An erg per second.}</p>
         *  <p>This is the unit of power in the CGS unit system.</p>
         */
        ERG_PER_SECOND( ERG.factor().divide( SECOND.factor(), VALUE_MATH_CONTEXT ), "erg/s" ),

        /**
         *  <p>{@summary A micro Watt.}</p>
         */
        MICROWATT( new BigDecimal( "1E-6" ), "µW" ),

        /**
         *  <p>{@summary A milli Watt.}</p>
         */
        MILLIWATT( new BigDecimal( "1E-3" ), "mW" ),

        /**
         *  <p>{@summary A BTU per hour.}</p>
         */
        BTU_PER_HOUR( BTU.factor().divide( HOUR.factor(), VALUE_MATH_CONTEXT ), "BTU/h" ),

        /**
         *  <p>{@summary A Watt.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        WATT( BigDecimal.ONE, "W", 1 ),

        /**
         *  <p>{@summary A Joule per second.}</p>
         */
        JOULE_PER_SECOND( WATT.factor(), "J/s", 1 ),

        /**
         *  <p>{@summary A Newton meter per second.}</p>
         */
        NEWTONMETER_PER_SECOND( WATT.factor(), "Nm/s", 1 ),

        /**
         *  <p>{@summary A Voltamper.} Used in electrical engineering to
         *  specify apparent power in alternating-current systems.</p>
         */
        VOLTAMPERE( WATT.factor(), "VA", 1 ),

        /**
         *  <p>{@summary A Foot-pound per second.}</p>
         */
        FOOT_POUND_PER_SECOND( new BigDecimal( "1.3558179483314004" ), "ft·lbf/s", 1 ),

        /**
         *  <p>{@summary A kilocalorie per hour.}</p>
         */
        KILOCALORIE_PER_HOUR( KILOCALORIE.factor().divide( HOUR.factor(), VALUE_MATH_CONTEXT ), "kcal/h", 1 ),

        /**
         *  <p>{@summary A calorie per second.}</p>
         */
        CALORIE_PER_SECOND( CALORIE.factor().divide( SECOND.factor(), VALUE_MATH_CONTEXT ), "cal/s", 1 ),

        /**
         *  <p>{@summary A kilopond meter per second.}</p>
         */
        KILOPONDMETER_PER_SECOND( new BigDecimal( "9.80665" ), "kp·m/s", 1 ),

        /**
         *  <p>{@summary A metric 'horsepower' (&quot;Pferdestärke&quot;) as
         *  used in Europe and Asia.}</p>
         */
        HORSE_POWER_METRIC( new BigDecimal( "735.49875" ), "PS" ),

        /**
         *  <p>{@summary An imperial/mechanical 'horsepower'.} This is used
         *  mainly in UK and the USA.</p>
         */
        HORSE_POWER_IMPERIAL( new BigDecimal( "745.699872" ), "hp" ),

        /**
         *  <p>{@summary An electrical 'horsepower'.} Exclusively used for
         *  electric motors.</p>
         */
        HORSE_POWER_ELECTRICAL( BigDecimal.valueOf( 746L ), "hp(E)" ),

        /**
         *  <p>{@summary A kilowatt.}</p>
         */
        KILOWATT( BigDecimal.valueOf( 1_000L ), "kW", 1 ),

        /**
         *  <p>{@summary A Megawatt.}</p>
         */
        MEGAWATT( BigDecimal.valueOf( 1_000_000L ), "MW", 1 ),

        /**
         *  <p>{@summary A gigawatt.}</p>
         */
        GIGAWATT( BigDecimal.valueOf( 1_000_000_000L ), "GW", 1 ),

        /**
         *  <p>{@summary A Terawatt.}</p>
         */
        TERAWATT( BigDecimal.valueOf( 1_000_000_000_000L ), "TW", 1 ),

        /**
         *  <p>{@summary A Solar luminosity factor.} This is used to compare
         *  star with each other.</p>
         *  <p>It is the IAU reference value (2015) for the mean radiant power
         *  of the Sun</p>
         */
        SOLAR_LUMINOSITY( new BigDecimal( "3.828E26" ), "L-Sun", 1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "L☉"; }
        };

            /*------------------------*\
        ====** Static Initialisations **=======================================
            \*------------------------*/
        static
        {
            for( final var unit : values() )
            {
                if( isNull( unit ) )
                {
                    //noinspection ProhibitedExceptionThrown
                    throw new NullPointerException( """
                    Unit "%s" is null!\
                    """.formatted( unit.name() ) );
                }
            }
        }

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
         *  <p>{@summary Creates a new {@class} instance, with a default
         *  precision of zero mantissa digits.}</p>
         *
         *  @param  factor  The factor.
         *  @param  unitSymbol    The unit symbol String.
         */
        private Unit( final BigDecimal factor, final String unitSymbol )
        {
            this( factor, unitSymbol, 0 );
        }   //  Unit()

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
        public final Unit baseUnit() { return WATT; }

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

            //---* Done *----------------------------------------------------------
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
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Power( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  PowerValue()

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
    public Power( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  PowerValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Power( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        //noinspection unchecked
        super( dimension, value, DEFAULT_VALIDATOR );
    }   //  PowerValue()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Power clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Power

/*
 *  End of File
 */