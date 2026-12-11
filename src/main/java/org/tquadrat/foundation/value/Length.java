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
 *  <p>{@summary The various instances of length &hellip;}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Length.java 1334 2026-12-11 16:19:13Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Length.java 1334 2026-12-11 16:19:13Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public enum Length implements DimensionWithLinearConversion
{
        /*------------------*\
    ====** Enum Declaration **=================================================
        \*------------------*/
    /**
     *  <p>{@summary An &#x00C5;ngström.}</p>
     */
    @SuppressWarnings( {"NonAsciiCharacters", "UnnecessaryUnicodeEscape"} )
    ÅNGSTRÖM( new BigDecimal( "0.0000000001" ), "\u212B" ),

    /**
     *  <p>{@summary A nanometer.}</p>
     */
    NANOMETER( new BigDecimal( "0.000000001" ), "nm" ),

    /**
     *  <p>{@summary A mikrometer.}</p>
     */
    MICROMETER( new BigDecimal( "0.000001" ), "µm" ),

    /**
     *  <p>{@summary A typographical dot.}</p>
     */
    PICA( new BigDecimal( "0.0003527777777778" ), "pica", 1 ),

    /**
     *  <p>{@summary A millimeter.}</p>
     */
    MILLIMETER( new BigDecimal( "0.001" ), "mm" ),

    /**
     *  <p>{@summary A centimeter.}</p>
     */
    CENTIMETER( new BigDecimal( "0.01" ), "cm",1 ),

    /**
     *  <p>{@summary An inch.}</p>
     */
    INCH( new BigDecimal( "0.0254" ), "in." ),

    /**
     *  <p>{@summary A decimeter.}</p>
     */
    DECIMETER( new BigDecimal( "0.1" ), "dm" ),

    /**
     *  <p>{@summary A foot (12
     *  {@linkplain #INCH inch}).}</p>
     */
    FOOT( new BigDecimal( "0.3048" ), "ft." ),

    /**
     *  <p>{@summary A yard (3
     *  {@linkplain #FOOT feet}).}</p>
     */
    YARD( new BigDecimal( "0.9144" ), "yd." ),

    /**
     *  <p>{@summary A meter.}</p>
     */
    METER( BigDecimal.ONE, "m", 1 ),

    /**
     *  <p>{@summary A fathom.}</p>
     */
    FATHOM( new BigDecimal( "1.852" ), "fth." ),

    /**
     *  <p>{@summary A cable length (1/10 of a
     *  {@linkplain #NAUTICAL_MILE sea mile}
     *  or 100
     *  {@linkplain #FATHOM fathom}).}</p>
     */
    CABLE( new BigDecimal( "185.2" ), "cbl." ),

    /**
     *  <p>{@summary A kilometer.}</p>
     */
    KILOMETER( new BigDecimal( "1000.0" ), "km", 1 ),

    /**
     *  <p>{@summary A mile (1760 yard).}</p>
     */
    MILE( new BigDecimal( "1609.3440" ), "mi." ),

    /**
     *  <p>{@summary A nautical or sea mile.}</p>
     */
    NAUTICAL_MILE( new BigDecimal( "1852.0" ), "NM" ),

    /**
     *  <p>{@summary An astronomical unit.}</p>
     */
    ASTRONOMICAL_UNIT( new BigDecimal( "149597870700.0" ), "AU", 1 ),

    /**
     *  <p>{@summary A light year.}</p>
     */
    LIGHTYEAR( new BigDecimal( "9460730472580800.0" ), "ly" ),

    /**
     *  <p>{@summary A parsec, according to the definition of the IAU.}</p>
     */
    PARSEC( new BigDecimal( "3.0857E16" ), "pc", 2 );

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
    private Length( final BigDecimal factor, final String unitSymbol )
    {
        this( factor, unitSymbol, 0 );
    }   //  Length()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  factor  The factor.
     *  @param  unitSymbol    The unit symbol String.
     *  @param  precision   The default precision.
     */
    private Length( final BigDecimal factor, final String unitSymbol, final int precision )
    {
        m_Factor = factor.stripTrailingZeros();
        m_UnitSymbol = unitSymbol;
        m_Precision = precision;
    }   //  Length()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    @SuppressWarnings( "unchecked" )
    public final Length baseUnit() { return METER; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final BigDecimal factor() { return m_Factor; }

    /**
     *  <p>{@summary Returns the {@code Length} instance for the given unit
     *  symbol.}</p>
     *
     *  @param  unitSymbol  The unit symbol.
     *  @return The respective instance.
     *  @throws IllegalArgumentException    The given unit is unknown.
     */
    public static final Length forUnit( final String unitSymbol ) throws IllegalArgumentException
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
//  enum Length

/*
 *  End of File
 */