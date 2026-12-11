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

import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;

/**
 *  <p>{@summary The various instances of area &hellip;}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Area.java 1331 2026-12-09 00:44:03Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Area.java 1331 2026-12-09 00:44:03Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public enum Area implements DimensionWithLinearConversion
{
        /*------------------*\
    ====** Enum Declaration **=================================================
        \*------------------*/
    /**
     *  <p>{@summary A square millimeter.}</p>
     */
    SQUARE_MILLIMETER( new BigDecimal( "0.000001" ), "mm^2" )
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
    SQUARE_CENTIMETER( new BigDecimal( "0.0001" ), "cm^2",1 )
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
    SQUARE_INCH( new BigDecimal( "0.00064516" ), "sqin" ),

    /**
     *  <p>{@summary A square foot (144
     *  {@linkplain #SQUARE_INCH square inch}).}</p>
     */
    SQUARE_FOOT( new BigDecimal( "0.092990304" ), "sqft" ),

    /**
     *  <p>{@summary A square yard (9
     *  {@linkplain #SQUARE_FOOT square feet}).}</p>
     */
    SQUARE_YARD( new BigDecimal( "0.83612736" ), "yd^2" )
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
    SQUARE_METER( BigDecimal.ONE, "m^2", 1 )
    {
        /**
         *  {@inheritDoc}
         */
        @Override
        public final String unitSymbolForPrinting() { return "m²"; }
    },

    /**
     *  <p>{@summary An Ar (a unit for areas, used in the EU and Switzerland).}
     *  It is 100 {@linkplain #SQUARE_METER square meter}.</p>
     */
    AR( new BigDecimal( "100.0" ), "a" ),

    /**
     *  <p>{@summary A %quot;Morgen&quot;, an ancient unit for areas that was
     *  used in Germany (and is still used sometimes).} It is 25
     *  {@linkplain #AR ar},
     *  2500
     *  {@linkplain #SQUARE_METER square meter}
     *  or &#188;
     *  {@linkplain #HEKTAR ha}.</p>
     */
    MORGEN( new BigDecimal( "2500" ), "Mg" ),

    /**
     *  <p>{@summary An acre.}</p>
     */
    ACRE( new BigDecimal( "4046.8564224" ), "ac" ),

    /**
     *  <p>{@summary A hektar (a unit for areas, used in the EU and Switzerland).} It is 100
     *  {@linkplain #AR a}
     *  or 10000
     *  {@linkplain #SQUARE_METER square meter}.</p>
     */
    HEKTAR( new BigDecimal( "10000.0" ), "ha" ),

    /**
     *  <p>{@summary A square kilometer.}</p>
     */
    SQUARE_KILOMETER( new BigDecimal( "1000000.0" ), "km^2", 3 )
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
    SQUARE_MILE( new BigDecimal( "2589988.110336" ), "sqmi" );

        /*------------*\
    ====** Attributes **=======================================================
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
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary Creates a new {@class} instance, with a default precision
     *  of zero mantissa digits.}</p>
     *
     *  @param  factor  The factor.
     *  @param  unitSymbol    The unit symbol String.
     */
    private Area( final BigDecimal factor, final String unitSymbol )
    {
        this( factor, unitSymbol, 0 );
    }   //  Area()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  factor  The factor.
     *  @param  unitSymbol    The unit symbol String.
     *  @param  precision   The default precision.
     */
    private Area( final BigDecimal factor, final String unitSymbol, final int precision )
    {
        m_Factor = factor.stripTrailingZeros();
        m_UnitSymbol = unitSymbol;
        m_Precision = precision;
    }   //  Area()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    @SuppressWarnings( "unchecked" )
    public final Area baseUnit() { return SQUARE_METER; }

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
    public static final Area forUnit( final String unitSymbol ) throws IllegalArgumentException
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
//  enum Area

/*
 *  End of File
 */