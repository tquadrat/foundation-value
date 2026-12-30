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
import org.tquadrat.foundation.value.Length.Unit;

/**
 *  <p>{@summary A value class for lengths.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Length.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Length.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Length extends ValueBase<Unit,Length>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of length units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Length.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Length.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary An &#x00C5;ngström.}</p>
         */
        @SuppressWarnings( {"NonAsciiCharacters", "UnnecessaryUnicodeEscape", "FieldNamingConvention"} )
        ÅNGSTRÖM( new BigDecimal( "0.0000000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "\u212B", 0 ),

        /**
         *  <p>{@summary A nanometer.}</p>
         */
        NANOMETER( new BigDecimal( "0.000000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "nm", 0 ),

        /**
         *  <p>{@summary A mikrometer.}</p>
         */
        MICROMETER( new BigDecimal( "0.000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "µm", 0),

        /**
         *  <p>{@summary A typographical dot.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        PICA( new BigDecimal( "0.0003527777777778" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "pica", 1 ),

        /**
         *  <p>{@summary A millimeter.}</p>
         */
        MILLIMETER( new BigDecimal( "0.001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mm", 1 ),

        /**
         *  <p>{@summary A centimeter.}</p>
         */
        CENTIMETER( new BigDecimal( "0.01" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cm",1 ),

        /**
         *  <p>{@summary An inch.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        INCH( new BigDecimal( "0.0254" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "in.", 1 ),

        /**
         *  <p>{@summary A decimeter.}</p>
         */
        DECIMETER( new BigDecimal( "0.1" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "dm", 1 ),

        /**
         *  <p>{@summary A foot (12
         *  {@linkplain #INCH inch}).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        FOOT( INCH.factor().multiply( BigDecimal.valueOf( 12L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ft.", 0 ),

        /**
         *  <p>{@summary A yard (3
         *  {@linkplain #FOOT feet}).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        YARD( FOOT.factor().multiply( BigDecimal.valueOf( 3L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "yd.", 0 ),

        /**
         *  <p>{@summary A meter.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        METER( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "m", 1 ),

        /**
         *  <p>{@summary A nautical or sea mile.}</p>
         */
        NAUTICAL_MILE( BigDecimal.valueOf( 1852L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "NM", 1 ),

        /**
         *  <p>{@summary A fathom.}</p>
         */
        FATHOM( NAUTICAL_MILE.factor().divide( BigDecimal.valueOf( 1000L ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "fth.", 0 ),

        /**
         *  <p>{@summary A cable length (1/10 of a
         *  {@linkplain #NAUTICAL_MILE sea mile}
         *  or 100
         *  {@linkplain #FATHOM fathom}).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" ) CABLE( FATHOM.factor().multiply( BigDecimal.valueOf( 100L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cbl.", 0 ),

        /**
         *  <p>{@summary A kilometer.}</p>
         */
        KILOMETER( BigDecimal.valueOf( 1_000 ).setScale( VALUE_SCALE, ROUNDING_MODE ), "km", 1 ),

        /**
         *  <p>{@summary A mile (1760 yard).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        MILE( YARD.factor().multiply( BigDecimal.valueOf( 1760L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mi.", 1 ),

        /**
         *  <p>{@summary An astronomical unit.}</p>
         */
        ASTRONOMICAL_UNIT( new BigDecimal( "149597870700.0" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "AU", 1 ),

        /**
         *  <p>{@summary A light year.}</p>
         */
        LIGHTYEAR( new BigDecimal( "9460730472580800.0" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ly", 0 ),

        /**
         *  <p>{@summary A parsec, according to the definition of the IAU.}</p>
         */
        PARSEC( new BigDecimal( "3.0857E16" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "pc", 2 );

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
         *  <p>{@summary {@constructor}}</p>>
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
        public final Unit baseUnit() { return METER; }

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
    private Length( final Length other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Length()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Length( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Length()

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
    public Length( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Length()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Length( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Length()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Length clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Length

/*
 *  End of File
 */