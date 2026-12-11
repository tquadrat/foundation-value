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
 *  <p>{@summary The various instances of data sizes (for files or free disk
 *  space or capacities of memory sticks …).}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: DataSize.java 1331 2026-12-09 00:44:03Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: DataSize.java 1331 2026-12-09 00:44:03Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public enum DataSize implements DimensionWithLinearConversion
{
        /*------------------*\
    ====** Enum Declaration **=================================================
        \*------------------*/
    /**
     *  <p>{@summary A single byte.}</p>
     */
    BYTE( BigDecimal.ONE, "Byte" ),

    /**
     *  <p>{@summary A Kilobyte (with 1000 bytes).}</p>
     */
    KILOBYTE( new BigDecimal( "1000.0" ), "kB" ),

    /**
     *  <p>{@summary A Kilobyte with 1024 bytes.}</p>
     */
    KIBIBYTE( new BigDecimal( "1024.0" ), "KiB" ),

    /**
     *  <p>{@summary A megabyte (the decimal form).}</p>
     */
    MEGABYTE( new BigDecimal( "1000000.0" ), "MB" ),

    /**
     *  <p>{@summary A megabyte in the binary form.}</p>
     */
    MEBIBYTE( new BigDecimal( "1048576.0" ), "MiB" ),

    /**
     *  <p>{@summary A gigabyte (the decimal form).}</p>
     */
    GIGABYTE( new BigDecimal( "1000000000.0" ), "GB" ),

    /**
     *  <p>{@summary A gigabyte in the binary form.}</p>
     */
    GIBIBYTE( new BigDecimal( "1073741824.0" ), "GiB" ),

    /**
     *  <p>{@summary A terabyte (the decimal form).}</p>
     */
    TERABYTE( new BigDecimal( "1000000000000.0" ), "TB" ),

    /**
     *  <p>{@summary A terabyte in the binary form.}</p>
     */
    TEBIBYTE( new BigDecimal( "1099511627776.0" ), "TiB" );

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
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  factor  The factor.
     *  @param  unitSymbol    The unit string.
     *  @param  precision   The default precision.
     */
    private DataSize( final BigDecimal factor, final String unitSymbol, final int precision )
    {
        m_Factor = factor.stripTrailingZeros();
        m_UnitSymbol = unitSymbol;
        m_Precision = precision;
    }   //  DataSize()

    /**
     *  <p>{@summary Creates a new {@class} instance, with a default precision
     *  of zero mantissa digits.}</p>
     *
     *  @param  factor  The factor.
     *  @param  unitSymbol    The unit string.
     */
    private DataSize( final BigDecimal factor, final String unitSymbol )
    {
        this( factor, unitSymbol, 0 );
    }   //  DataSize()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    @SuppressWarnings( "unchecked" )
    public final DataSize baseUnit() { return BYTE; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final BigDecimal factor() { return m_Factor; }

    /**
     *  <p>{@summary Returns the {@class} instance for the given unit.}</p>
     *
     *  @param  unit    The unit.
     *  @return The respective instance.
     *  @throws IllegalArgumentException    The given unit is unknown.
     */
    public static final DataSize forUnit( final String unit ) throws IllegalArgumentException
    {
        requireNotEmptyArgument( unit, "unit" );

        final var retValue = stream( values() )
            .filter( v -> v.unitSymbol().equals( unit ) )
            .findFirst()
            .orElseThrow( () -> new IllegalArgumentException( format( MSG_UnknownUnit, unit ) ) );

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
//  enum DataSize

/*
 *  End of File
 */