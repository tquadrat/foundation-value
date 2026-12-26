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
import static java.math.RoundingMode.HALF_DOWN;
import static java.math.RoundingMode.HALF_EVEN;
import static java.math.RoundingMode.UP;
import static java.util.Arrays.stream;
import static java.util.function.UnaryOperator.identity;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.lang.Objects.requireValidArgument;
import static org.tquadrat.foundation.value.internal.Tools.retrieveName;

import java.io.Serial;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.i18n.Text;
import org.tquadrat.foundation.i18n.Translation;
import org.tquadrat.foundation.lang.value.Dimension;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Temperature.Unit;

/**
 *  <p>{@summary A value class for temperatures.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Temperature.java 1360 2026-12-25 17:23:50Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: Temperature.java 1360 2026-12-25 17:23:50Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class Temperature extends ValueBase<Unit,Temperature>
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The various instances of temperature units &hellip;}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: Temperature.java 1360 2026-12-25 17:23:50Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @SuppressWarnings( "NewClassNamingConvention" )
    @ClassVersion( sourceVersion = "$Id: Temperature.java 1360 2026-12-25 17:23:50Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public enum Unit implements Dimension
    {
            /*------------------*\
        ====** Enum Declaration **=============================================
            \*------------------*/
        /**
         *  <p>{@summary Kelvin.}</p>
         */
        @Text
        (
            description = "Kelvin",
            translations =
            {
                @Translation( language = "de", text = "Kelvin" ),
                @Translation( language = "en", text = "Kelvin" )
            }
        )
        KELVIN( identity(), identity(), "K", 2, v -> v.signum() >= 0 ),

        /**
         *  <p>{@summary Celsius.}</p>
         */
        @Text
        (
            description = "Celsius",
            translations =
            {
                @Translation( language = "de", text = "Grad Celsius" ),
                @Translation( language = "en", text = "Celsius" )
            }
        )
        CELSIUS(
            kelvinValue -> kelvinValue.subtract( new BigDecimal( "273.15" ) ),
            celsiusValue -> celsiusValue.add( new BigDecimal( "273.15" ) ),
            "C",
            1,
            v -> v.compareTo( new BigDecimal( "-273.15" ) ) >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°C"; }
        },

        /**
         *  <p>{@summary Fahrenheit}</p>
         */
        @Text
        (
            description = "Fahrenheit",
            translations =
            {
                @Translation( language = "de", text = "Grad Fahrenheit" ),
                @Translation( language = "en", text = "Fahrenheit" )
            }
        )
        FAHRENHEIT(
            kelvinValue -> kelvinValue.multiply( BigDecimal.valueOf( 9 ) ).divide( BigDecimal.valueOf( 5 ), CALCULATION_MATH_CONTEXT ).subtract( new BigDecimal( "459.67") ),
            fahrenheitValue -> fahrenheitValue.add( new BigDecimal( "459.67" ) ).multiply( BigDecimal.valueOf( 5 ) ).divide( BigDecimal.valueOf( 9 ), CALCULATION_MATH_CONTEXT ),
            "F",
            1,
            v -> v.compareTo( new BigDecimal( "-459.67" ) ) >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°F"; }
        },

        /**
         *  <p>{@summary Rankine.}</p>
         */
        @Text
        (
            description = "Rankine",
            translations =
            {
                @Translation( language = "de", text = "Grad Rankine" ),
                @Translation( language = "en", text = "Rankine" )
            }
        )
        RANKINE(
            kelvinValue -> kelvinValue.multiply( BigDecimal.valueOf( 9 ) ).divide( BigDecimal.valueOf( 5 ), CALCULATION_MATH_CONTEXT ),
            rankineValue -> rankineValue.multiply( BigDecimal.valueOf( 5 ) ).divide( BigDecimal.valueOf( 9 ), CALCULATION_MATH_CONTEXT ),
            "Ra",
            1,
            v -> v.signum() >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°Ra"; }
        },

        /**
         *  <p>{@summary Delisle.}</p>
         */
        @Text
        (
            description = "Delisle",
            translations =
            {
                @Translation( language = "de", text = "Grad Delisle" ),
                @Translation( language = "en", text = "Delisle" )
            }
        )
        DELISLE(
            kelvinValue -> new BigDecimal( "373.15" ).subtract( kelvinValue ).multiply( BigDecimal.valueOf( 3L ) ).divide( BigDecimal.TWO, CALCULATION_MATH_CONTEXT ),
            delisleValue -> new BigDecimal( "373.15" ).subtract( delisleValue.multiply( BigDecimal.TWO ).divide( BigDecimal.valueOf( 3 ), CALCULATION_MATH_CONTEXT ) ),
            "De",
            1,
            v -> v.compareTo( new BigDecimal( "559.725" ) ) <= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°De"; }
        },

        /**
         *  <p>{@summary Réaumur.}</p>
         */
        @Text
        (
            description = "Réaumur",
            translations =
            {
                @Translation( language = "de", text = "Grad Réaumur" ),
                @Translation( language = "en", text = "Réaumur" )
            }
        )
        REAUMUR(
            kelvinValue -> kelvinValue.subtract( new BigDecimal( "273.15" ) ).multiply( BigDecimal.valueOf( 4 ) ).divide( BigDecimal.valueOf( 5 ), CALCULATION_MATH_CONTEXT ),
            reaumurValue -> reaumurValue.multiply( BigDecimal.valueOf( 5 ) ).divide( BigDecimal.valueOf( 4 ), CALCULATION_MATH_CONTEXT ).add( new BigDecimal( "273.15" ) ),
            "Re",
            1,
            v -> v.compareTo( new BigDecimal( "-218.52" ) ) >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°Ré"; }
        },

        /**
         *  <p>{@summary Newton.}</p>
         *  <p>Yes, there is really a unit &quot;<i>Newton</i>&quot; for
         *  temperatures! It was introduced by Isaac Newton at the beginning of
         *  the 18<sup>th</sup> century, but was not well established.</p>
         */
        @Text
        (
            description = "Newton",
            translations =
            {
                @Translation( language = "de", text = "Grad Newton" ),
                @Translation( language = "en", text = "Newton" )
            }
        )
        NEWTON(
            kelvinValue -> kelvinValue.subtract( new BigDecimal( "273.15" ) ).multiply( BigDecimal.valueOf( 33 ).divide( BigDecimal.valueOf( 100 ), CALCULATION_MATH_CONTEXT ) ),
            newtonValue -> newtonValue.multiply( BigDecimal.valueOf( 100 ) ).divide( BigDecimal.valueOf( 33 ), CALCULATION_MATH_CONTEXT ).add( new BigDecimal( "273.15" ) ),
            "N",
            1,
            v -> v.compareTo( new BigDecimal( "-90.1395" ) ) >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°N"; }
        },

        /**
         *  <p>{@summary Rømer.}</p>
         */
        @SuppressWarnings( {"NonAsciiCharacters", "FieldNamingConvention"} )
        @Text
        (
            description = "Rømer",
            translations =
            {
                @Translation( language = "de", text = "Grad Rømer" ),
                @Translation( language = "en", text = "Rømer" )
            }
        )
        RØMER(
            kelvinValue -> kelvinValue.subtract( new BigDecimal( "273.15" ) ).multiply( BigDecimal.valueOf( 21 ) ).divide( BigDecimal.valueOf( 40 ), CALCULATION_MATH_CONTEXT ).add( new BigDecimal( "7.5" ) ),
            romerValue -> romerValue.subtract( new BigDecimal( "7.5" ) ).multiply( BigDecimal.valueOf( 40 ) ).divide( BigDecimal.valueOf( 21 ), CALCULATION_MATH_CONTEXT ).add( new BigDecimal( "273.15" ) ),
            "Ro",
            1,
            v -> v.compareTo( new BigDecimal( "-135.90375" ) ) >= 0 )
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String unitSymbolForPrinting() { return "°Rø"; }
        };

            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The conversion for the given value from Kelvin to this
         *  unit.}</p>
         */
        private final Function<BigDecimal,BigDecimal> m_FromKelvin;

        /**
         *  <p>{@summary The conversion for the given value from this unit to
         *  Kelvin.}</p>
         */
        private final Function<BigDecimal,BigDecimal> m_ToKelvin;

        /**
         *  <p>{@summary The default precision.}</p>
         */
        private final int m_Precision;

        /**
         *  <p>{@summary The unit string.}</p>
         */
        private final String m_UnitSymbol;

        /**
         *  <p>The unit specific validation.</p>
         */
        private final Predicate<BigDecimal> m_Validation;

            /*------------------------*\
        ====** Static Initialisations **=======================================
            \*------------------------*/
            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>
         *
         *  @param  fromKelvin  The conversion from Kelvin.
         *  @param  toKelvin    The conversion to Kelvin.
         *  @param  unitSymbol    The unit symbol String.
         *  @param  precision   The default precision.
         *  @param  validation  The unit specific validation.
         */
        private Unit( final UnaryOperator<BigDecimal> fromKelvin, final UnaryOperator<BigDecimal> toKelvin, final String unitSymbol, final int precision, final Predicate<BigDecimal> validation )
        {
            m_FromKelvin = fromKelvin.andThen( v -> v.round( TEMPERATURE_MATH_CONTEXT ) );
            m_ToKelvin = toKelvin.andThen( v -> v.round( TEMPERATURE_MATH_CONTEXT ) );
            m_UnitSymbol = unitSymbol;
            m_Precision = precision;
            m_Validation = validation;
        }   //  Temperature()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @SuppressWarnings( "unchecked" )
        @Override
        public final Unit baseUnit() { return KELVIN; }

        /**
         *  {@inheritDoc}
         */
        @Override
//        public final UnaryOperator<BigDecimal> fromBase() { return m_FromKelvin.andThen( v -> v.setScale( VALUE_SCALE, ROUNDING_MODE ) )::apply; }
        public final UnaryOperator<BigDecimal> fromBase() { return m_FromKelvin::apply; }
       /**
         *  {@inheritDoc}
         */
        @Override
        public final int getPrecision() { return m_Precision; }

        /**
         *  {@inheritDoc}
         */
        @Override
//        public final UnaryOperator<BigDecimal> toBase() { return m_ToKelvin.andThen( v -> v.setScale( VALUE_SCALE, ROUNDING_MODE ) )::apply; }
        public final UnaryOperator<BigDecimal> toBase() { return m_ToKelvin::apply; }

        /**
         *  {@inheritDoc}
         */
        @Override
        public final String toString()
        {
            final var retValue = retrieveName( this );

            //---* Done *------------------------------------------------------
            return retValue;
        }   //  toString()

        /**
         *  {@inheritDoc}
         */
        @Override
        public final String unitSymbol() { return m_UnitSymbol; }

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
         *  <p>{@summary Validates whether the given value is above absolute
         *  0.}</p>
         *
         *  @param  value   The value to test.
         *  @return {@true} if the temperature value is above or at least equal
         *      to absolute 0, {@false} otherwise.
         */
        @SuppressWarnings( {"BooleanMethodNameMustStartWithQuestion", "BooleanMethodIsAlwaysInverted"} )
        public final boolean validateAbsoluteZero( final BigDecimal value )
        {
            final var retValue = m_Validation.test( requireNonNullArgument( value, "value" ) );

            //---* Done *------------------------------------------------------
            return retValue;
        }   //  validateAbsoluteZero()
    }
    //  enum Unit

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The validator for temperatures.}</p>
     *  <p>A temperature in Kelvin may not be less than 0.</p>
     */
    private static final BiPredicate<Unit, BigDecimal> TEMPERATURE_VALIDATOR = ( _, value) -> !(value.signum() < 0);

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

    /**
     *  The
     *  {@link java.math.MathContext}
     *  used by this class.
     */
    private static final MathContext TEMPERATURE_MATH_CONTEXT;

    static
    {
        TEMPERATURE_MATH_CONTEXT = new MathContext( 34, HALF_EVEN );
    }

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
    private Temperature( final Temperature other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Temperature()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Temperature( final Unit dimension, final BigDecimal value )
    {
        super(
            requireNonNullArgument( dimension, "dimension" ),
            requireValidArgument( value, "value", dimension.m_Validation, (_,v) -> """
                %1$s: The value "%2$.5f" indicates a temperature below absolute 0\
                """.formatted( dimension.name(), v.doubleValue() ) ),
            TEMPERATURE_VALIDATOR
        );
    }   //  TemperatureValue()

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
    public Temperature( final Unit dimension, final String value ) throws NumberFormatException
    {
        this( dimension, new BigDecimal( requireNotBlankArgument( value, "value" ) ) );
    }   //  TemperatureValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Temperature( final Unit dimension, final N value )
    {
        this( dimension, BigDecimal.valueOf( requireNonNullArgument( value, "value" ).doubleValue() ) );
    }   //  TemperatureValue()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Temperature clone()
    {
        @SuppressWarnings( "cast" )
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Temperature

/*
 *  End of File
 */