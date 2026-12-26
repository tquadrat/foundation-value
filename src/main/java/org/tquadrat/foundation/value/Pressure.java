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
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Pressure.Unit;

/**
 *  <p>{@summary A value class for pressure values.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Pressure.java 1354 2026-12-20 16:10:30Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: Pressure.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Pressure extends ValueBase<Unit,Pressure>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of pressure unit.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Pressure.java 1354 2026-12-20 16:10:30Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Pressure.java 1354 2026-12-20 16:10:30Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A milli Pascal.}</p>
         */
        MILLI_PASCAL( new BigDecimal( "0.001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mPa" ),

        /**
         *  <p>{@summary One Pascal.}</p>
         */
        PASCAL( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "Pa" ),

        /**
         *  <p>{@summary Same as
         *  {@link #PASCAL},
         *  but a different unit.}</p>
         */
        NEWTON_PER_SQUAREMETER( PASCAL.factor(), "N/m^2" )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "N/m²"; }
        },

        /**
         *  <p>{@summary A hekto Pascal.}</p>
         */
        HEKTO_PASCAL( BigDecimal.valueOf( 100L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "hPa" ),

        /**
         *  <p>{@summary A milli bar; same as
         *  {@link #HEKTO_PASCAL}.}</p>
         */
        MILLI_BAR( HEKTO_PASCAL.factor(), "mbar" ),

        /**
         *  <p>{@summary A Torr.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        TORR( new BigDecimal( "133.322368421" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Torr" ),

        /**
         *  <p>{@summary A mm of Mercury; same as
         *  {@link #TORR}.}</p>
         */
        MILLIMETER_OF_MERCURY( TORR.factor(), "mmHg" ),

        /**
         *  <p>{@summary An inch of Mercury.}</p>
         */
        INCH_OF_MERCURY( new BigDecimal( "3386.3881578" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "inHg" ),

        /**
         *  <p>{@summary A kilo Pascal.}</p>
         */
        KILO_PASCAL( BigDecimal.valueOf( 1_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kPa" ),

        /**
         *  <p>{@summary A psi.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        PSI( new BigDecimal( "6894.757293178" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "psi" ),

        /**
         *  <p>{@summary A technical <i>atmosphere</i> (at).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        AT( new BigDecimal( "98066.5" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "at" ),

        /**
         *  <p>{@summary A <i>bar</i>.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        BAR( BigDecimal.valueOf( 100_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "bar" ),

        /**
         *  <p>{@summary A physical <i>atmosphere</i> (atm).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        ATM( new BigDecimal( "101325.2738" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "atm" ),

        /**
         *  <p>{@summary A mega Pascal.}</p>
         */
        MEGA_PASCAL( BigDecimal.valueOf( 1_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MPa" ),

        /**
         *  <p>{@summary Same as
         *  {@link #MEGA_PASCAL},
         *  but a different unit.}</p>
         */
        NEWTON_PER_SQUAREMILLIMETER( MEGA_PASCAL.factor(), "N/mm^2" )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "N/mm²"; }
        };

            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The factor.}</p>
         */
        private final BigDecimal m_Factor;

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
         *  @param  unitSymbol    The unit string.
         */
        private Unit( final BigDecimal factor, final String unitSymbol )
        {
            m_Factor = factor.stripTrailingZeros();
            m_UnitSymbol = unitSymbol;
        }   //  Pressure()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        @SuppressWarnings( "unchecked" )
        public final Unit baseUnit() { return PASCAL; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@class} instance for the given unit.}</p>
         *
         *  @param  unitSymbol    The unit symbol.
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
     *  @param  other   The other instance that will be copied.
     *  @param  dimension   The dimension.
     */
    @SuppressWarnings( "unused" )
    private Pressure( final Pressure other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Pressure()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Pressure( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, null );
    }   //  PressureValue()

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
    public Pressure( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, null );
    }   //  PressureValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Pressure( final Unit dimension, final N value )
    {
        super( dimension, value, null );
    }   //  PressureValue()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Pressure clone()
    {
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Pressure

/*
 *  End of File
 */