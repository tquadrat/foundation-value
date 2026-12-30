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
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.value.Length.Unit.CENTIMETER;
import static org.tquadrat.foundation.value.Length.Unit.FOOT;
import static org.tquadrat.foundation.value.Length.Unit.INCH;
import static org.tquadrat.foundation.value.Length.Unit.KILOMETER;
import static org.tquadrat.foundation.value.Length.Unit.MILE;
import static org.tquadrat.foundation.value.Length.Unit.MILLIMETER;
import static org.tquadrat.foundation.value.Length.Unit.YARD;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;

/**
 *  <p>{@summary A value class for areas.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Area extends ValueBase<Area.Unit,Area>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of area units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Area.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A square millimeter.}</p>
         */
        SQUARE_MILLIMETER( MILLIMETER.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mm^2", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "mm²"; }
        },

        /**
         *  <p>{@summary A square centimeter.}</p>
         */
        SQUARE_CENTIMETER( CENTIMETER.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cm^2",1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "cm²"; }
        },

        /**
         *  <p>{@summary A square inch.}</p>
         */
        SQUARE_INCH( INCH.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "sqin", 1 ),

        /**
         *  <p>{@summary A square foot (144
         *  {@linkplain #SQUARE_INCH square inch}).}</p>
         */
        SQUARE_FOOT( FOOT.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "sqft", 2 ),

        /**
         *  <p>{@summary A square yard (9
         *  {@linkplain #SQUARE_FOOT square feet}).}</p>
         */
        SQUARE_YARD( YARD.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "yd^2", 2 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "yd²"; }
        },

        /**
         *  <p>{@summary A square_meter.}</p>
         */
        SQUARE_METER( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "m^2", 1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "m²"; }
        },

        /**
         *  <p>{@summary An Ar (a unit for areas, used in the EU and
         *  Switzerland).} It is 100 {@linkplain #SQUARE_METER square
         *  meter}.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        AR( BigDecimal.valueOf( 100L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "a", 1 ),

        /**
         *  <p>{@summary A %quot;Morgen&quot;, an ancient unit for areas that
         *  was used in Germany (and is still used sometimes).} It is 25
         *  {@linkplain #AR ar},
         *  2500
         *  {@linkplain #SQUARE_METER square meter}
         *  or &#188;
         *  {@linkplain #HEKTAR ha}.</p>
         */
        MORGEN( BigDecimal.valueOf( 2_500L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Mg", 0 ),

        /**
         *  <p>{@summary An acre.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        ACRE( new BigDecimal( "4046.8564224" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ac", 0 ),

        /**
         *  <p>{@summary A hektar (a unit for areas, used in the EU and
         *  Switzerland).} It is 100
         *  {@linkplain #AR a}
         *  or 10000
         *  {@linkplain #SQUARE_METER square meter}.</p>
         */
        HEKTAR( BigDecimal.valueOf( 10_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ha", 1 ),

        /**
         *  <p>{@summary A square kilometer.}</p>
         */
        SQUARE_KILOMETER( KILOMETER.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "km^2", 3 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "km²"; }
        },

        /**
         *  <p>{@summary A square mile (1760
         *  {@linkplain #SQUARE_YARD square yard)}.}</p>
         */
        SQUARE_MILE( MILE.factor().pow( 2, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "sqmi", 3 );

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
        public final Unit baseUnit() { return SQUARE_METER; }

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
     *  <p>{@summary The validator for areas.}</p>
     *  <p>An area may not be less than 0.</p>
     */
    private static final BiPredicate<Unit, BigDecimal> AREA_VALIDATOR = ( _, value) -> !(value.signum() < 0);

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
    private Area( final Area other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Area()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Area( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, AREA_VALIDATOR );
    }   //  Area()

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
    public Area( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, AREA_VALIDATOR );
    }   //  Area()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Area( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, AREA_VALIDATOR );
    }   //  Area()

    /**
     *  <p>{@summary Creates a new {@class} instance.} An area can be
     *  determined by multiplication of length and width.</p>
     *
     *  @param  dimension   The dimension.
     *  @param  length  The length.
     *  @param  width   The width.
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    public Area( final Unit dimension, final Length length, final Length width )
    {
        super( Unit.SQUARE_METER, requireNonNullArgument( length, "length" ).baseValue().multiply( requireNonNullArgument( width, "width" ).baseValue() ), AREA_VALIDATOR );
        setUnit( requireNonNullArgument( dimension, "dimension" ) );
    }   //  Area()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Area clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Area

/*
 *  End of File
 */