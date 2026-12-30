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
import static org.tquadrat.foundation.value.Mass.Unit.KILOTON;
import static org.tquadrat.foundation.value.Mass.Unit.MEGATON;
import static org.tquadrat.foundation.value.Time.Unit.HOUR;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Energy.Unit;

/**
 *  <p>{@summary A value class for energy values.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Energy.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Energy.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Energy extends ValueBase<Unit,Energy>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of energy units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Energy.java 1361 2026-12-26 17:01:22Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @ClassVersion( sourceVersion = "$Id: Energy.java 1361 2026-12-26 17:01:22Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary An electron volt.}</p>
         */
        ELECTRONVOLT( new BigDecimal( "1.602176634E-19" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "eV", 0 ),

        /**
         *  <p>{@summary An erg.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        ERG( new BigDecimal( "1E-7").setScale( VALUE_SCALE, ROUNDING_MODE ), "erg", 0 ),

        /**
         *  <p>{@summary A Joule.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        JOULE( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "J", 1 ),

        /**
         *  <p>{@summary A calorie.}</p>
         */
        CALORIE( new BigDecimal( "4.1868" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "cal", 0 ),

        /**
         *  <p>{@summary A kilo Joule.}</p>
         */
        KILOJOULE( BigDecimal.valueOf( 1_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kJ", 3 ),

        /**
         *  <p>{@summary A British Thermal Unit (BTU).}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        BTU( new BigDecimal( "1055.05585262" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "BTU", 2 ),

        /**
         *  <p>{@summary A kilo calorie.}</p>
         */
        KILOCALORIE( CALORIE.factor().multiply( BigDecimal.valueOf( 1_000L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kcal", 3 ),

        /**
         *  <p>{@summary A kilopond meter.}</p>
         */
        KILOPONDMETER( new BigDecimal( "9.80665" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kpm", 1 ),

        /**
         *  <p>{@summary A Mega Joule.}</p>
         */
        MEGAJOULE( BigDecimal.valueOf( 1_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MJ", 3 ),

        /**
         *  <p>{@summary A Watt per hour.}</p>
         */
        WATT_HOUR( JOULE.factor().multiply( HOUR.factor() ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Wh", 1 ),

        /**
         *  <p>{@summary A kilo Watt per hour.}</p>
         */
        KILOWATT_HOUR( WATT_HOUR.factor().multiply( BigDecimal.valueOf( 1_000 ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kWh", 1 ),

        /**
         *  <p>{@summary A Mega Watt per hour.}</p>
         */
        MEGAWATT_HOUR( KILOWATT_HOUR.factor().multiply( BigDecimal.valueOf( 1_000 ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "MWh", 3 ),

        /**
         *  <p>{@summary The energy equivalent of one kg TNT}. This is usually
         *  used to rate the power of (nuclear) bombs or other explosives.</p>
         */
        KILOGRAM_TNT( new BigDecimal( "4.184E+6" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kg(TNT)", 0 ),

        /**
         *  <p>{@summary A Giga Joule.}</p>
         */
        GIGAJOULE( BigDecimal.valueOf( 1_000_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "GJ", 3 ),

        /**
         *  <p>{@summary A Tera Joule.}</p>
         */
        TERAJOULE( BigDecimal.valueOf( 1_000_000_000_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "TJ", 3 ),

        /**
         *  <p>{@summary The energy equivalent of one thousand tons of TNT}.
         *  This is usually used to rate the power of (nuclear) bombs or other
         *  explosives.</p>
         */
        KILOTON_TNT( KILOGRAM_TNT.factor().multiply( KILOTON.factor() ), "kT(TNT)", 1 ),

        /**
         *  <p>{@summary The energy equivalent of one million tons of TNT}.
         *  This is usually used to rate the power of (nuclear) bombs or other
         *  explosives.</p>
         */
        MEGATON_TNT( KILOTON_TNT.factor().multiply( MEGATON.factor() ), "MT(TNT)", 1 ),

        /**
         *  <p>{@summary A quad.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        QUAD( new BigDecimal( "1055.05585262E+15" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "quad", 0 ),

        /**
         *  <p>{@summary A foe (or a 'bethe').}</p>
         *  <p>A {@code foe} is used to express the large amount of energy
         *  released by a supernova. An acronym for &quot;[ten to the power of]
         *  fifty-one ergs&quot;, the term was introduced by Gerald E. Brown of
         *  Stony Brook University in his work with Hans Bethe, because
         *  <cite>&quot;it came up often enough in our work&quot;</cite>.</p>
         *  <p>Without mentioning the foe, Steven Weinberg proposed in 2006
         *  &quot;a new unit called the bethe ({@code B})&quot; with the same
         *  value, to &quot;<i>replace</i>&quot; it.</p>
         *  <p>This unit of measure is convenient because a supernova typically
         *  releases about one {@code foe} of observable energy in a very short
         *  period (which can be measured in seconds).</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        FOE( new BigDecimal( "1E+44" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "foe", 0 ),

        /**
         *  <p>{@summary A bethe.}</p>
         *  <p>This is the same as
         *  {@link #FOE foe}.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" ) BETHE( FOE.factor(), "B", 0 );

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
        public final Unit baseUnit() { return JOULE; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@code Energy} instance for the given unit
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
    private Energy( final Energy other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Energy()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Energy( final Unit dimension, final BigDecimal value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Energy()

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
    public Energy( final Unit dimension, final String value ) throws NumberFormatException
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Energy()

    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Energy( final Unit dimension, final N value )
    {
        //---* Daddy's performing the null check ... *-------------------------
        super( dimension, value, null );
    }   //  Energy()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Energy clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Energy

/*
 *  End of File
 */