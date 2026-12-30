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
import static java.math.RoundingMode.UP;
import static java.util.FormattableFlags.ALTERNATE;
import static java.util.FormattableFlags.LEFT_JUSTIFY;
import static java.util.Locale.ROOT;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.hash;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.lang.value.DimensionedValue.CALCULATION_MATH_CONTEXT;
import static org.tquadrat.foundation.util.StringUtils.padRight;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Formattable;
import java.util.Formatter;
import java.util.IllegalFormatException;
import java.util.Locale;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.UnlikelyExceptionError;
import org.tquadrat.foundation.lang.Objects;

/**
 *  <p>{@summary A value type for currency values.}</p>
 *  <p>As there is no constant conversion between currencies, this value type
 *  is not implementing the interface
 *  {@link org.tquadrat.foundation.lang.value.DimensionedValue}.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: CurrencyValue.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.0.4
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "SerializableDeserializableClassInSecureContext" )
@ClassVersion( sourceVersion = "$Id: CurrencyValue.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.0.4" )
public final class CurrencyValue implements Cloneable, Comparable<CurrencyValue>, Formattable, Serializable
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The unit for the value.}</p>
     *
     *  @serial
     */
    private final Currency m_Unit;

    /**
     *  <p>{@summary The numerical value for this instance.}</p>
     *
     *  @serial
     */
    private final BigDecimal m_Value;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class:
     *  {@value}.}</p>
     */
    @Serial
    private static final long serialVersionUID = -2075489505691464486L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  unit   The unit.
     *  @param  value  The value.
     */
    public CurrencyValue( final Currency unit, final BigDecimal value )
    {
        m_Unit = requireNonNullArgument( unit, "unit" );
        m_Value = requireNonNullArgument( value, "value" ).stripTrailingZeros();
    }   //  CurrencyValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  unit   The unit.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     */
    public CurrencyValue( final Currency unit, final String value ) throws NumberFormatException
    {
        this( unit, new BigDecimal( requireNotEmptyArgument( value, "value" ) ) );
    }   //  CurrencyValue()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  unit   The unit.
     *  @param  value   The value.
     */
    public <N extends Number> CurrencyValue( final Currency unit, final N value )
    {
        this( unit, new BigDecimal( requireNonNullArgument( value, "value" ).toString() ) );
    }   //  CurrencyValue()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Adds the given currency value to this one and returns the
     *  result as a new instance of {@class}.} This instance remains
     *  unaffected.</p>
     *
     *  @param  other   The value to add.
     *  @return The result.
     *  @throws IllegalArgumentException    The currencies are different.
     */
    public final CurrencyValue add( final CurrencyValue other )
    {
        if( !m_Unit.equals( requireNonNullArgument( other, "other" ).m_Unit ) )
        {
            throw new IllegalArgumentException( """
                The currencies do not match: %1$s != %2$s\
                """. formatted( m_Unit, other.m_Unit ) );
        }
        final var retValue = new CurrencyValue( m_Unit, m_Value.add( other.m_Value ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  add()

    /**
     *  <p>{@summary Returns the amount.}</p>
     *
     *  @return The numerical value for this instance of {@code CurrencyValue}.
     */
    public final BigDecimal baseValue() { return m_Value; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final CurrencyValue clone()
    {
        final CurrencyValue retValue;
        try
        {
            retValue = (CurrencyValue) super.clone();
        }
        catch( final CloneNotSupportedException e )
        {
            throw new UnlikelyExceptionError( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()

    /**
     *  {@inheritDoc}
     *
     *  @throws IllegalArgumentException    The currencies for both values are
     *      different.
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    @Override
    public final int compareTo( final CurrencyValue other )
    {
        if( !m_Unit.equals( requireNonNullArgument( other, "other" ).m_Unit ) )
        {
            throw new IllegalArgumentException( """
                Cannot compare "%1$s" and "%2$s" because the currency differs\
                """.formatted( this, other ) );
        }
        final var retValue = Integer.signum( m_Value.compareTo( other.m_Value ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  compareTo()

    /**
     *  <p>{@summary Converts this currency value into a value for the given
     *  other currency, by multiplying this value with the given conversion
     *  factor.}</p>
     *  <p>This method creates a new instance of {@class}, this instance
     *  remains unchanged.</p>
     *  <p>If the given currency is the same as the current one, an
     *  {@link IllegalArgumentException}
     *  is thrown if the conversion factor is not equal to 1.0; otherwise the
     *  current instance will be returned.</p>
     *
     *  @param  newCurrency The currency for the conversion.
     *  @param  conversionFactor    The conversion factor; must be greater than
     *      0.0.
     *  @return The converted currency value.
     */
    public final CurrencyValue convert( final Currency newCurrency, final double conversionFactor )
    {
        final var retValue = convert( newCurrency, BigDecimal.valueOf( conversionFactor ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  <p>{@summary Converts this currency value into a value for the given
     *  other currency, by multiplying this value with the given conversion
     *  factor.}</p>
     *  <p>This method creates a new instance of {@class}, this instance
     *  remains unchanged.</p>
     *  <p>If the given currency is the same as the current one, an
     *  {@link IllegalArgumentException}
     *  is thrown if the conversion factor is not equal to 1.0; otherwise the
     *  current instance will be returned.</p>
     *
     *  @param  newCurrency The currency for the conversion.
     *  @param  conversionFactor    The conversion factor; must be greater than
     *      0.0.
     *  @return The converted currency value.
     */
    public final CurrencyValue convert( final Currency newCurrency, final String conversionFactor )
    {
        final var factor = new BigDecimal( requireNotBlankArgument( conversionFactor, "conversionFactor" ) );
        final var retValue = convert( newCurrency, factor );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  <p>{@summary Converts this currency value into a value for the given
     *  other currency, by multiplying this value with the given conversion
     *  factor.}</p>
     *  <p>This method creates a new instance of {@class}, this instance
     *  remains unchanged.</p>
     *  <p>If the given currency is the same as the current one, an
     *  {@link IllegalArgumentException}
     *  is thrown if the conversion factor is not equal to 1.0; otherwise the
     *  current instance will be returned.</p>
     *
     *  @param  newCurrency The currency for the conversion.
     *  @param  conversionFactor    The conversion factor; must be greater than
     *      0.0.
     *  @return The converted currency value.
     */
    public final CurrencyValue convert( final Currency newCurrency, final BigDecimal conversionFactor )
    {
        if( !requireNonNullArgument( conversionFactor, "conversionFactor" ).abs().equals( conversionFactor ) )
        {
            throw new IllegalArgumentException( """
                The conversionFactor is less than 0: %f\
                """.formatted( conversionFactor ) );
        }
        if( conversionFactor.equals( BigDecimal.ZERO ) )
        {
            throw new IllegalArgumentException( "The conversionFactor is 0" );
        }
        var retValue = this;
        if( m_Unit.equals( requireNonNullArgument( newCurrency, "newCurrency" ) ) )
        {
            if( !conversionFactor.equals( BigDecimal.ONE ) )
            {
                throw new IllegalArgumentException( """
                    The new currency is same, but the conversionFactor is not 1: %f
                    """.formatted( conversionFactor ) );
            }
        }
        else
        {
            retValue = new CurrencyValue( newCurrency, m_Value.multiply( conversionFactor ) );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  <p>{@summary Creates a new copy of this value.}</p>
     *
     *  @return The copy.
     *
     *  @see Object#clone()
     */
    public final CurrencyValue copy()
    {
        final var retValue = clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  copy()

    /**
     *  <p>{@summary Creates a new instance of {@class} for a different
     *  {@link Currency}.}</p>
     *
     *  @param  unit    The {@code Currency} for the new value.
     *  @param  conversionFactor    The value for this instance multiplied with
     *      the given factor results in the value for the instance.
     *  @return The new instance.
     */
    public final CurrencyValue copy( final Currency unit, final BigDecimal conversionFactor )
    {
        final var retValue = new CurrencyValue( requireNonNullArgument( unit, "unit" ), m_Value.multiply( requireNonNullArgument( conversionFactor, "conversionFactor" ), CALCULATION_MATH_CONTEXT ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  copy()

    /**
     *  <p>{@summary Divides this currency value by the given value and returns
     *  the result as a new instance of {@class}.} This instance remains
     *  unaffected.</p>
     *  <p>The division is using the
     *  {@link java.math.RoundingMode RoundingMode}
     *  {@link java.math.RoundingMode#UP UP}</p>
     *
     *  @param  divisor The value for the division; may not be 0.0.
     *  @return The division result.
     */
    public final CurrencyValue divide( final BigDecimal divisor )
    {
        if( requireNonNullArgument( divisor, "divisor" ).equals( BigDecimal.ZERO ) )
        {
            throw new IllegalArgumentException( "The divisor is 0" );
        }
        final var retValue = new CurrencyValue( m_Unit, m_Value.divide( divisor, UP ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  divide()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean equals( final Object obj )
    {
        var retValue = this == obj;
        if( !retValue && (obj instanceof final CurrencyValue other ) )
        {
            retValue = Objects.equals( m_Unit, other.m_Unit ) && Objects.equals( m_Value, other.m_Value );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  equals()

    /**
     *  {@inheritDoc}
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Currency#getSymbol(Locale) currency symbol},
     *  too.</p>
     *
     *  @note In case the {@code formatter} argument is {@null}, this
     *      method throws a {@code NullPointerException} and <i>not</i> the
     *      usual {@code NullArgumentException}, because this method is usually
     *      called by instances of {@code java.util.Formatter}, and those do
     *      not know about our special exceptions.
     *
     *  @throws NullPointerException    The {@code formatter} argument is
     *      {@null}.
     *
     *  @see java.util.Formatter
     */
    @SuppressWarnings( "ProhibitedExceptionThrown" )
    @Override
    public final void formatTo( final Formatter formatter, final int flags, final int width, final int precision )
    {
        if( isNull( formatter ) ) throw new NullPointerException( "formatter is null" );

        var s = toString( formatter.locale(), width, precision < 0 ? m_Unit.getDefaultFractionDigits() : precision, (flags & ALTERNATE) == ALTERNATE );

        if( ((flags & LEFT_JUSTIFY) == LEFT_JUSTIFY) && (width > s.trim().length()) )
        {
            s = padRight( s.trim(), width );
        }

        /*
         * We do not use Formatter.out().append() because we do not know how to
         * handle the IOException that could be thrown from
         * Appendable.append(). Using Formatter.format() assumes that Formatter
         * knows ...
         */
        formatter.format( "%s", s );
    }   //  formatTo()

    /**
     *  <p>{@summary Returns the unit for the value.}</p>
     *
     *  @return The unit.
     */
    public final Currency getUnit() { return m_Unit; }

    /**
     *  <p>{@summary Returns the given percentage of this currency value.} This
     *  instance remains unaffected.</p>
     *  <p>The division is using the
     *  {@link java.math.RoundingMode RoundingMode}
     *  {@link java.math.RoundingMode#UP UP}</p>
     *
     *  @param  percentage  The percentage.
     *  @return An instance of {@class} with a value that matches the given
     *      percentage of this one.
     */
    public final CurrencyValue getPercentage( final BigDecimal percentage )
    {
        final var retValue = new CurrencyValue(
            m_Unit,
            m_Value.divide( BigDecimal.valueOf( 100L ), UP )
                .multiply( requireNonNullArgument( percentage, "percentage" ) )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  getPercentage()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final int hashCode() { return hash( m_Value, m_Unit ); }

    /**
     *  <p>{@summary Multiplies this currency value by the given value and
     *  returns the result as a new instance of {@class}.} This instance
     *  remains unaffected.</p>
     *
     *  @param  multiplicand    The value for the multiplication.
     *  @return The multiplication result.
     */
    public final CurrencyValue multiply( final BigDecimal multiplicand )
    {
        final var retValue = new CurrencyValue( m_Unit, m_Value.multiply( requireNonNullArgument( multiplicand, "multiplicand" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  multiply()

    /**
     *  <p>{@summary Subtracts the given currency value to this one and
     *  returns the result as a new instance of {@class}.} This instance
     *  remains unaffected.</p>
     *
     *  @param  other   The value to subtract.
     *  @return The result.
     *  @throws IllegalArgumentException    The currencies are different.
     */
    public final CurrencyValue subtract( final CurrencyValue other )
    {
        if( !m_Unit.equals( requireNonNullArgument( other, "other" ).m_Unit ) )
        {
            throw new IllegalArgumentException( """
                The currencies do not match: %1$s != %2$s\
                """. formatted( m_Unit, other.m_Unit ) );
        }
        final var retValue = new CurrencyValue( m_Unit, m_Value.subtract( other.m_Value ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  subtract()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>currency symbol</i>&gt;</code></pre>
     *  <p>and for the
     *  {@linkplain Locale#getDefault() default Locale},
     *  like &quot;{@code 4.50 €}&quot;, where the Locale determines the
     *  decimal separator.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Currency#getSymbol(Locale) currency symbol}, too.</p>
     *
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision – The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @return The String representation for this value.
     */
    public final String toString( final int width, final int precision )
    {
        final var retValue = toString( Locale.getDefault(), width, precision );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>currency symbol</i>&gt;</code></pre>
     *  <p>and for the
     *  {@linkplain Locale#getDefault() default Locale},
     *  like &quot;{@code 4.50 €}&quot;, where the Locale determines the
     *  decimal separator.</p>
     *  <p>The precision is taken from the
     *  {@link Currency#getDefaultFractionDigits() currency}
     *  and applied to the numerical part only. The width includes the
     *  {@linkplain Currency#getSymbol(Locale) currency symbol}, too.</p>
     *
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @return The String representation for this value.
     */
    public final String toString( final int width )
    {
        final var retValue = toString( width, m_Unit.getDefaultFractionDigits() );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>currency symbol</i>&gt;</code></pre>
     *  <p>for the given
     *  {@link Locale}
     *  that determines the decimal separator, like &quot;{@code 4.50 €}&quot;
     *  vs. &quot;{@code 4,50 €}&quot;.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Currency#getSymbol(Locale) currency symbol}, too.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision – The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @return The String representation for this value.
     */
    public final String toString( final Locale locale, final int width, final int precision )
    {
        final var retValue = toString( locale, width, precision, false );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>currency symbol</i>&gt;</code></pre>
     *  <p>for the given
     *  {@link Locale}
     *  that determines the decimal separator, like &quot;{@code 4.50 €}&quot;
     *  vs. &quot;{@code 4,50 €}&quot;.</p>
     *  <p>The precision is taken from the
     *  {@link Currency#getDefaultFractionDigits() currency}
     *  and applied to the numerical part only. The width includes the
     *  {@linkplain Currency#getSymbol(Locale) currency symbol}, too.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @return The String representation for this value.
     */
    public final String toString( final Locale locale, final int width )
    {
        final var retValue = toString( locale, width, m_Unit.getDefaultFractionDigits() );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>currency symbol</i>&gt;</code></pre>
     *  <p>for the given
     *  {@link Locale}
     *  that determines the decimal separator, like &quot;{@code 4.50 €}&quot;
     *  vs. &quot;{@code 4,50 €}&quot;.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain org.tquadrat.foundation.lang.value.Dimension#unitSymbol() unit symbol}, too.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision – The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @param  useNiceUnit {@true} if the method
     *      {@link org.tquadrat.foundation.lang.value.Dimension#unitSymbolForPrinting() unitSymbolForPrinting()}
     *      should be used to retrieve the unit symbol, {@false} if the
     *      usual one is sufficient.
     *  @return The String representation for this value.
     */
    public final String toString( final Locale locale, final int width, final int precision, final boolean useNiceUnit )
    {
        requireNonNullArgument( locale, "locale" );
        final var unitSymbol = useNiceUnit ? m_Unit.getSymbol( locale ) : m_Unit.getCurrencyCode();
        final var effectiveWidth = width - unitSymbol.length() - 1;

        final var format = new StringBuilder( "%" );
        if( effectiveWidth > 0 ) format.append( effectiveWidth );
        if( precision >= 0 ) format.append( "." ).append( precision );
        format.append( "f %s" );

        final var retValue = format( locale, format.toString(), m_Value, unitSymbol );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format that is defined by the provided format String.</p>
     *  <p>That format String must contain exactly one '%f' tag and one '%s'
     *  tag; the first takes the numerical value, the second the unit.</p>
     *  <p>The provided
     *  {@link Locale}
     *  determines the decimal separator and the optional thousands'
     *  separator.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  format  The format String.
     *  @param  useNiceUnit {@true} if the method
     *      {@link org.tquadrat.foundation.lang.value.Dimension#unitSymbolForPrinting() unitSymbolForPrinting()}
     *      should be used to retrieve the unit symbol, {@false} if the
     *      usual one is sufficient.
     *  @return The String representation for this value.
     *  @throws IllegalFormatException  The provided format String is invalid.
     *
     *  @see java.util.Formatter
     */
    public final String toString( final Locale locale, final String format, final boolean useNiceUnit ) throws IllegalFormatException
    {
        requireNonNullArgument( locale, "locale" );
        final var unitSymbol = useNiceUnit ? m_Unit.getSymbol( locale ) : m_Unit.getCurrencyCode();
        final var retValue = format( locale, requireNotEmptyArgument( format, "format" ), m_Value, unitSymbol );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString() { return toString( ROOT, -1, m_Unit.getDefaultFractionDigits(), false ); }
}
//  class CurrencyValue

/*
 *  End of File
 */