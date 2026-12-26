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
import static org.tquadrat.foundation.value.Length.Unit.DECIMETER;
import static org.tquadrat.foundation.value.Length.Unit.FOOT;
import static org.tquadrat.foundation.value.Length.Unit.INCH;
import static org.tquadrat.foundation.value.Length.Unit.KILOMETER;
import static org.tquadrat.foundation.value.Length.Unit.MILE;
import static org.tquadrat.foundation.value.Length.Unit.MILLIMETER;
import static org.tquadrat.foundation.value.Length.Unit.PARSEC;
import static org.tquadrat.foundation.value.Length.Unit.YARD;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Volume.Unit;

/**
 *  <p>{@summary A value class for volumes.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Volume.java 1353 2026-12-20 16:09:56Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Volume.java 1353 2026-12-20 16:09:56Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Volume extends ValueBase<Unit,Volume>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of volume units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Volume.java 1353 2026-12-20 16:09:56Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Volume.java 1353 2026-12-20 16:09:56Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A cubic millimeter.}</p>
         */
        CUBIC_MILLIMETER( MILLIMETER.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mm^3", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "mm³"; }
        },

        /**
         *  <p>{@summary A micro liter.}</p>
         */
        MICRO_LITER( CUBIC_MILLIMETER.factor(), "µl", 0 ),

        /**
         *  <p>{@summary A cubic centimeter.}</p>
         */
        CUBIC_CENTIMETER( CENTIMETER.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cm^3", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "cm³"; }
        },

        /**
         *  <p>{@summary A milliliter.}</p>
         */
        MILLI_LITER( CUBIC_CENTIMETER.factor(), "ml", 1 ),

        /**
         *  <p>{@summary A centiliter.}</p>
         */
        CENTI_LITER( new BigDecimal( "0.00001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cl", 0 ),

        /**
         *  <p>{@summary A cubic inch.}</p>
         */
        CUBIC_INCH( INCH.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "in^3",1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "in³"; }
        },

        /**
         *  <p>{@summary An imperial fluid ounce.}</p>
         */
        FLUID_OUNCE_IMPERIAL( new BigDecimal( "0.0000284130625" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "floz", 1 ),

        /**
         *  <p>{@summary A deciliter.}</p>
         */
        DECI_LITER( new BigDecimal( "0.0001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "dl", 0 ),

        /**
         *  <p>{@summary A pint liquid imperial.}</p>
         */
        PINT_LIQUID_IMPERIAL( new BigDecimal( "0.00056826128524935" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "pt",1 ),

        /**
         *  <p>{@summary A cubic decimeter.}</p>
         */
        CUBIC_DECIMETER( DECIMETER.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "dm^3",1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "dm³"; }
        },

        /**
         *  <p>{@summary A litre.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        LITER( CUBIC_DECIMETER.factor(), "l",1 ),

        /**
         *  <p>{@summary A bucket (&quot;Eimer&quot; in German).} Obviously,
         *  this is not an official unit for a volume, but it is used quit
         *  often on a colloquial basis in Germany and other German-speaking
         *  countries to describe an amount of about 10&nbsp;litres.</p>
         */
        BUCKET( LITER.factor().multiply( BigDecimal.TEN ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Eimer", 0 ),

        /**
         *  <p>{@summary A US (liquid) gallon.}</p>
         */
        US_GALLON( new BigDecimal( "0.003785411784" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "USGallon",1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "US Gallon"; }
        },

        /**
         *  <p>{@summary An imperial gallon.}</p>
         */
        GALLON( new BigDecimal( "0.00454609" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "gal",1 ),

        /**
         *  <p>{@summary A cubic foot.}</p>
         */
        CUBIC_FOOT( FOOT.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ft^3", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "ft³"; }
        },

        /**
         *  <p>{@summary A hekto litre.}</p>
         */
        HEKTO_LITER( new BigDecimal( "0.1" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "hl",1 ),

        /**
         *  <p>{@summary A barrel as used for mineral oil.}</p>
         */
        BARREL_OIL( new BigDecimal( "0.158987294928" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "barrel(oil)", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "barrel (oil)"; }
        },

        /**
         *  <p>{@summary An imperial barrel.}</p>
         */
        IMPERIAL_BARREL( new BigDecimal( "0.16365924" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "barrel(imperial)",1 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "barrel (imperial)"; }
        },

        /**
         *  <p>{@summary A cubic yard.}</p>
         */
        CUBIC_YARD( YARD.factor().pow( 3, CALCULATION_MATH_CONTEXT ), "yd^3", 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "yd³"; }
        },

        /**
         *  <p>{@summary A cubic meter.}</p>
         */
        CUBIC_METER( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "m^3",3 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "m³"; }
        },

        /**
         *  <p>{@summary A &quot;Festmeter&quot;; this is used (in Germany) to
         *  specify an amount of wood.}</p>
         */
        FESTMETER( CUBIC_METER.factor(), "Festmeter",1 ),

        /**
         *  <p>{@summary A ton as used by <i>Traveller</i>® to specify the
         *  volume of a starship or other space going vessels or orbital
         *  installations.} It is defined as the volume of one metric ton or
         *  1000&nbsp;kg of liquid hydrogen (H<sub>2</sub>) with a specific
         *  density of 71&nbsp;kg/m<sup>3</sup>.</p>
         *  <p>The <i>Traveller</i>® literature also uses a value of
         *  13.5&nbsp;m<sup>3</sup>, based on the dimensions used with ship
         *  floor plans: a square on such a plan has a side length of
         *  1.5&nbsp;m and the room height is taken as 3&nbsp;m, with each
         *  square is the equivalent of half a ton
         *  (or 6.75&nbsp;m<sup>3</sup>). For mapping purposes this is a valid
         *  approximation.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        TON( new BigDecimal( "14.084507").setScale( VALUE_SCALE, ROUNDING_MODE ), "ton", 1 ),

        /**
         *  <p>{@summary A cubic kilometer.}</p>
         */
        CUBIC_KILO_METER( KILOMETER.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "km^3",3 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "km³"; }
        },

        /**
         *  <p>{@summary A cubic mile.}</p>
         */
        CUBIC_MILE( MILE.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mi^3", 3 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "mi³"; }
        },

        /**
         *  <p>{@summary A cubic parsec.}</p>
         */
        CUBIC_PARSEC( PARSEC.factor().pow( 3, CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "pc^3", 1 )
         {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "pc³"; }
        };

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
        public final Unit baseUnit() { return CUBIC_METER; }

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

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The validator for volumes.}</p>
     *  <p>A volume may not be less than 0.</p>
     */
    private static final BiPredicate<Unit,BigDecimal> VOLUME_VALIDATOR = ( _, value) -> !(value.signum() < 0);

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
    private Volume( final Volume other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Volume()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Volume( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, VOLUME_VALIDATOR );
    }   //  Volume()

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
    public Volume( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, VOLUME_VALIDATOR );
    }   //  Volume()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Volume( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, VOLUME_VALIDATOR );
    }   //  Volume()

    /**
     *  <p>{@summary Creates a new {@class} instance.}</p>
     *  <p>A volume can be determined by multiplication of length, width and
     *  height.</p>
     *
     *  @param  dimension   The dimension.
     *  @param  length  The length.
     *  @param  width   The width.
     *  @param  height  The height.
     */
    public Volume( final Unit dimension, @SuppressWarnings( "UseOfConcreteClass" ) final Length length, @SuppressWarnings( "UseOfConcreteClass" ) final Length width, @SuppressWarnings( "UseOfConcreteClass" ) final Length height )
    {
        super( Unit.CUBIC_METER, requireNonNullArgument( length, "length" ).baseValue()
            .multiply( requireNonNullArgument( width, "width" ).baseValue() )
            .multiply( requireNonNullArgument( height, "height" ).baseValue() ), VOLUME_VALIDATOR );
        setUnit( requireNonNullArgument( dimension, "dimension" ) );
    }   //  Volume()

    /**
     *  <p>{@summary Creates a new {@class} instance.}</p>
     *  <p>A volume can be determined by multiplication of ground area and
     *  height.</p>
     *
     *  @param  dimension   The dimension.
     *  @param  area    The ground area.
     *  @param  height  The height.
     */
    public Volume( final Unit dimension, @SuppressWarnings( "UseOfConcreteClass" ) final Area area, @SuppressWarnings( "UseOfConcreteClass" ) final Length height )
    {
        super( Unit.CUBIC_METER, requireNonNullArgument( area, "area" ).baseValue()
            .multiply( requireNonNullArgument( height, "height" ).baseValue() ), VOLUME_VALIDATOR );
        setUnit( requireNonNullArgument( dimension, "dimension" ) );
    }   //  Volume()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Volume clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Volume

/*
 *  End of File
 */