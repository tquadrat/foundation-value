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
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Mass.Unit;

/**
 *  <p>{@summary A value class for weights and masses (although this is not
 *  really the same, from a physical or scientific point of
 *  view&nbsp;...).}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Mass.java 1354 2026-12-20 16:10:30Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Mass.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Mass extends ValueBase<Unit,Mass>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of units of masses and weights
     *  (although this is not really the same, from a physical or scientific
     *  point of view&nbsp;...).}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Mass.java 1354 2026-12-20 16:10:30Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Mass.java 1354 2026-12-20 16:10:30Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements DimensionWithLinearConversion
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary A milligram.}</p>
         */
        MILLIGRAM( new BigDecimal( "0.000001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "mg", 0 ),

        /**
         *  <p>{@summary An imperial pound (Avoirdupois), 7000
         *  {@linkplain #GRAIN grain}.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        POUND( new BigDecimal( "0.45359237" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "lb.", 1 ),

        /**
         *  <p>{@summary An English grain.} This unit is still in use to define
         *  the mass of firearm bullets, arrow heads, or the explosives load
         *  for firearm cartridges.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        GRAIN( POUND.factor().divide( BigDecimal.valueOf( 7000 ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "gr.", 1 ),

        /**
         *  <p>{@summary A metric carat; this is defined as 0.2&nbsp;g.}
         *  Although no unit sign is officially defined, the use of
         *  &quot;ct&quot; is widely accepted. That is why we use it here as
         *  well.</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        CARAT( new BigDecimal( "0.0002" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "ct", 1 ),

        /**
         *  <p>{@summary A gram.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        GRAM( new BigDecimal( "0.001" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "g", 1 ),

        /**
         *  <p>{@summary An ounce (Avoirdupois), a 1/16 of a
         *  {@linkplain #POUND pound}.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        OUNCE( POUND.factor().divide( BigDecimal.valueOf( 16L ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "oz.", 1 ),

        /**
         *  <p>{@summary A dram (Avoirdupois), a 1/16 of an
         *  {@linkplain #OUNCE ounce}.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        DRAM( OUNCE.factor().divide( BigDecimal.valueOf( 16L ), CALCULATION_MATH_CONTEXT ).setScale( VALUE_SCALE, ROUNDING_MODE ), "dr.", 1 ),

        /**
         *  <p>{@summary A troy ounce (same as <i>Apothecaries Ounce</i>, as
         *  used for precious metals).}</p>
         */
        TROY_OUNCE( new BigDecimal( "0.0311034768" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "oz.tr.", 1 ),

        /**
         *  <p>{@summary A kilogram.}</p>
         */
        KILOGRAM( BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), "kg", 3),

        /**
         *  <p>{@summary A stone; although abandoned since 1985, it will still
         *  be used in some Commonwealth countries to determine the body
         *  weight.}</p>
         *  <p>1&nbsp;st&nbsp;=&nbsp;14&nbsp;{@linkplain #POUND lb.}&nbsp;=&nbsp;224&nbsp;{@linkplain #OUNCE oz.}&nbsp;=&nbsp;3584&nbsp;{@linkplain #DRAM dr.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        STONE( POUND.factor().multiply( BigDecimal.valueOf( 14L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "st", 0 ),

        /**
         *  <p>{@summary A Zentner.} This is the German version with
         *  50&nbsp;kg. In Austria and Switzerland, a Zentner is 100&nbsp;kg
         *  which corresponds to a
         *  {@link #DOPPELZENTNER}
         *  (or one
         *  {@link DECITON}).</p>
         *  <p>This weight unit is often used for coal, potatoes, grain and
         *  alike.</p>
         */
        ZENTNER( BigDecimal.valueOf( 50L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Ztr.", 0 ),

        /**
         *  <p>{@summary A Deciton (metric).}
         */
        DECITON( BigDecimal.valueOf( 100L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "dt", 2 ),

        /**
         *  <p>{@summary A Doppelzentner.} This is the German version with
         *  100&nbsp;kg.</p>
         *  <p>This weight unit is often used for coal, potatoes, grain and
         *  alike.</p>
         */
        DOPPELZENTNER( DECITON.factor(), "q", 0 ),

        /**
         *  <p>{@summary A short ton (2000 pound avoirdupois).}</p>
         */
        SHORT_TON( new BigDecimal( "907.18474" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "to.", 1 ),

        /**
         *  <p>{@summary A metric ton.}</p>
         */
        @SuppressWarnings( "FieldNamingConvention" )
        TON( BigDecimal.valueOf( 1_000L ).setScale( VALUE_SCALE, ROUNDING_MODE ), "t", 3 ),

        /**
         *  <p>{@summary A kilo ton.}</p>
         */
        KILOTON( TON.factor().multiply( BigDecimal.valueOf( 1_000L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "kt", 3 ),

        /**
         *  <p>{@summary A mega ton (metric).}</p>
         */
        MEGATON( KILOTON.factor().multiply( BigDecimal.valueOf( 1_000L ) ).setScale( VALUE_SCALE, ROUNDING_MODE ), "Mt", 3 ),

        /**
         *  <p>{@summary The mass of our planet Earth.} This is often used when
         *  comparing masses of astronomical objects.</p>
         */
        EARTH_MASS( new BigDecimal( "5.9722E+24" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "EarthMass", 1 ),

        /**
         *  <p>{@summary The (estimated) mass of our sun.} This is often used when
         *  comparing stars.</p>
         */
        SOLAR_MASS( new BigDecimal( "1.989E+30" ).setScale( VALUE_SCALE, ROUNDING_MODE ), "SolarMass", 1 );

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
         *  @param  unitSymbol    The unit string.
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
        @SuppressWarnings( "unchecked" )
        @Override
        public final Unit baseUnit() { return KILOGRAM; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final BigDecimal factor() { return m_Factor; }

        /**
         *  <p>{@summary Returns the {@class} instance for the given unit.}</p>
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
     *  <p>{@summary The validator for masses.}</p>
     *  <p>A mass may not be less than 0.</p>
     */
    private static final BiPredicate<Mass.Unit,BigDecimal> MASS_VALIDATOR = ( _, value) -> !(value.signum() < 0);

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
    private Mass( final Mass other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Mass()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Mass( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, MASS_VALIDATOR );
    }   //  MassValue()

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
    public Mass( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, MASS_VALIDATOR );
    }   //  MassValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Mass( final Unit dimension, final N value )
    {
        super( dimension, value, MASS_VALIDATOR );
    }   //  MassValue()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Mass clone()
    {
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Mass

/*
 *  End of File
 */