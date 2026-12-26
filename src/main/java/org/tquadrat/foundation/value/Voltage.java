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
import org.tquadrat.foundation.value.Voltage.Unit;

/**
 *  <p>{@summary A value class for electrical voltage.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Voltage.java 1358 2026-12-24 16:44:14Z tquadrat $
 *  @since 0.25.18
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Voltage.java 1358 2026-12-24 16:44:14Z tquadrat $" )
@API( status = STABLE, since = "0.25.18" )
public final class Voltage extends ValueBase<Unit,Voltage>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of voltage units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Voltage.java 1358 2026-12-24 16:44:14Z tquadrat $
     *  @since 0.25.18
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Voltage.java 1358 2026-12-24 16:44:14Z tquadrat $" )
    @API( status = STABLE, since = "0.25.18" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A nano volt.}</p>
         */
        NANOVOLT( new BigDecimal( "0.000000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "nV" ),

        /**
         *  <p>{@summary A mikro volt.}</p>
         */
        MICROVOLT( new BigDecimal( "0.000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "µV" ),

        /**
         *  <p>{@summary A milli volt.}</p>
         */
        MILLIVOLT( new BigDecimal( "0.001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mV" ),

        /**
         *  <p>{@summary A volt.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        VOLT( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "V", 1 ),

        /**
         *  <p>{@summary A statvolt.} The dimension for electrical voltage from
         *  the CGS or Gauß system.</p>
         */
        STAT_VOLT( new BigDecimal( "299.792458" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "statV", 1 ),

        /**
         *  <p>{@summary A kilo volt.}</p>
         */
        KILOVOLT( BigDecimal.valueOf( 1_000 ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kV", 1 ),

        /**
         *  <p>{@summary A mega volt.}</p>
         */
        MEGAVOLT( BigDecimal.valueOf( 1_000_000 ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MV", 1 ),

        /**
         *  <p>{@summary The Planck Voltage.}</p>
         */
        PLANCK_VOLTAGE( new BigDecimal( "1.0429E27" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "PlanckVoltage", 1 );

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
        public final Unit baseUnit() { return VOLT; }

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
    private Voltage( final Voltage other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Voltage()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Voltage( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Voltage()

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
    public Voltage( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Voltage()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Voltage( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Voltage()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Voltage clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Voltage

/*
 *  End of File
 */