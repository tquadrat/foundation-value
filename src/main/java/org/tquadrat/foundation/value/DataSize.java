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
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.DataSize.Unit;

/**
 *  <p>{@summary A value class for byte values, as for file sizes, disk
 *  capacities or alike.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: DataSize.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: DataSize.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class DataSize extends ValueBase<Unit,DataSize>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of data sizes (for files or free disk
     *  space or capacities of memory sticks …).}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: DataSize.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: DataSize.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A single byte.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        BYTE( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "Byte" ),

        /**
         *  <p>{@summary A Kilobyte (with 1000 bytes).}</p>
         */
        KILOBYTE( BigDecimal.valueOf( 1_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kB" ),

        /**
         *  <p>{@summary A Kilobyte with 1024 bytes.}</p>
         */
        KIBIBYTE( BigDecimal.valueOf( 1_024L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "KiB" ),

        /**
         *  <p>{@summary A megabyte (the decimal form).}</p>
         */
        MEGABYTE( BigDecimal.valueOf( 1_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MB" ),

        /**
         *  <p>{@summary A megabyte in the binary form.}</p>
         */
        MEBIBYTE( KIBIBYTE.factor().multiply( BigDecimal.valueOf( 1_024L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MiB" ),

        /**
         *  <p>{@summary A gigabyte (the decimal form).}</p>
         */
        GIGABYTE( BigDecimal.valueOf( 1_000_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "GB" ),

        /**
         *  <p>{@summary A gigabyte in the binary form.}</p>
         */
        GIBIBYTE( MEBIBYTE.factor().multiply( BigDecimal.valueOf( 1_024L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "GiB" ),

        /**
         *  <p>{@summary A terabyte (the decimal form).}</p>
         */
        TERABYTE( BigDecimal.valueOf( 1_000_000_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "TB" ),

        /**
         *  <p>{@summary A terabyte in the binary form.}</p>
         */
        TEBIBYTE( GIBIBYTE.factor().multiply( BigDecimal.valueOf( 1_024L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "TiB" );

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
        }   //  Unit()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        @SuppressWarnings( "unchecked" )
        public final Unit baseUnit() { return BYTE; }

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
        public static final Unit forUnit( final String unit ) throws IllegalArgumentException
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
        public final int getPrecision() { return 0; }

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
     *  <p>{@summary The validator for data sizes.}</p>
     *  <p>A data size may not be less than 0.</p>
     *
     *  @since 0.25.18
     */
    @API( status = INTERNAL, since = "0.25.18" )
    private static final BiPredicate<Unit,BigDecimal> DATASIZE_VALIDATOR = ( _, value) -> !(value.signum() < 0);

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class: {@value}.}</p>
     *
     * @hidden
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
    private DataSize( final DataSize other, final DataSize.Unit dimension )
    {
        super( other, dimension );
    }   //  DataSize()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public DataSize( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, DATASIZE_VALIDATOR );
    }   //  DataSize()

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
    public DataSize( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, DATASIZE_VALIDATOR );
    }   //  DataSize()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> DataSize( final Unit dimension, final N value )
    {
        super( dimension, value, DATASIZE_VALIDATOR );
    }   //  DataSize()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final DataSize clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class DataSize

/*
 *  End of File
 */