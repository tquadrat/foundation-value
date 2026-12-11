/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.value;

import static java.util.FormattableFlags.ALTERNATE;
import static java.util.FormattableFlags.LEFT_JUSTIFY;
import static java.util.regex.Pattern.compile;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.hash;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.mapFromNull;
import static org.tquadrat.foundation.lang.Objects.nonNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;
import static org.tquadrat.foundation.lang.Objects.requireValidArgument;
import static org.tquadrat.foundation.lang.Objects.requireValidNonNullArgument;
import static org.tquadrat.foundation.util.StringUtils.Padding.PADDING_LEFT;
import static org.tquadrat.foundation.util.StringUtils.Padding.PADDING_RIGHT;
import static org.tquadrat.foundation.util.StringUtils.isEmptyOrBlank;
import static org.tquadrat.foundation.util.StringUtils.isNotEmptyOrBlank;
import static org.tquadrat.foundation.util.StringUtils.pad;
import static org.tquadrat.foundation.util.StringUtils.splitString;

import java.io.Serializable;
import java.net.URI;
import java.util.Formattable;
import java.util.FormattableFlags;
import java.util.Formatter;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.Objects;

/**
 *  <p>{@summary The representation of a phone number.}</p>
 *  <p>ITU-T E.164 defines the international numbering plan (how phone numbers
 *  are composed and how dialling works): country code plus national number, at
 *  most 15 digits in total, and so on.</p>
 *  <p>The maximum length is more or less a recommendation, several countries
 *  (including Germany) allow longer numbers, and dialling controls do not
 *  count against the length, too.</p>
 *  <p>A phone number is written in the form
 *  &quot;{@code +49 231 1234567}&quot;; this is defined in ITU-T E.123.</p>
 *  <p>This class interprets that standard a bit more strict as it does not
 *  allow brackets to indicate optional parts of a phone number. This means
 *  that a phone number in the form &quot;{@code +49 (0)231 1234567}&quot; will
 *  fail the validation.</p>
 *  <p>This class will also allow so called &quot;Vanity Code&quot; instead of
 *  the subscriber code; these are sequences of digits and uppercase letters
 *  that can be translated to a phone number; refer to
 *  {@link #translateVanityCode(String)}
 *  for more details.</p>
 *  <p>Related standards:</p>
 *  <ul>
 *      <li>ITU-T E.123: notation for printing and displaying numbers (the
 *      spacing, plus sign, and so on)</li>
 *      <li>RFC 3966: the tel: URI scheme (tel:+49-231-1234567)</li>
 *      <li>DIN 5008: the German standard for writing phone numbers, which is
 *      based on E.123</li>
 *  </ul>
 *  <p>This class uses the tilde (&quot;{@code ~}&quot;) to indicate that it
 *  must be waited for a dial tone before the dialling process can be
 *  continued.</p>
 *  <p>Extensions that cannot be dialled directly are prefixed with
 *  {@value #PREFIX_EXT_E123}, both in input and in output.</p>
 *  <p>The method
 *  {@link #toString()}
 *  returns an internal format; if you want to present the phone number in an
 *  output to a user, you should use either
 *  {@link #formatted()}
 *  or
 *  {@link #formatted(boolean)}.</p>
 *  <p>Instances of {@class} can be inserted in
 *  {@linkplain String#format(String, Object...) formatted string}
 *  directly (without calling {@code toString()} or {@code formatted()} on
 *  them), because {@class} implements
 *  {@link Formattable};
 *  if the
 *  {@link FormattableFlags#ALTERNATE ALTERNATE}
 *  flag (&quot;{@code %#s}&quot;) is set, the vanity code is printed instead
 *  of the subscriber code – if available.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: PhoneNumber.java 1332 2026-12-10 15:36:21Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( {"OverlyComplexClass", "ClassWithTooManyMethods"} )
@ClassVersion( sourceVersion = "$Id: PhoneNumber.java 1332 2026-12-10 15:36:21Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class PhoneNumber implements Formattable, Serializable
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The definition of a dialer.}</p>
     *  <p>An implementation of this class takes the phone number and provides
     *  it to a dialer facility, perhaps after applying some modifications.</p>
     *  <p>This is a
     *  {@linkplain FunctionalInterface function interface}
     *  whose functional method is
     *  {@link #dial(char[],char[],char[],char[],boolean)}.</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: PhoneNumber.java 1332 2026-12-10 15:36:21Z tquadrat $
     *  @since 0.25.17
     *
     *  @UMLGraph.link
     */
    @FunctionalInterface
    @ClassVersion( sourceVersion = "$Id: PhoneNumber.java 1332 2026-12-10 15:36:21Z tquadrat $" )
    @API( status = STABLE, since = "0.25.17" )
    public interface Dialer
    {
            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  <p>{@summary Dials the given phone number.}</p>
         *  <p>The array will contain only the digits 0 to 9, hashtags,
         *  asterisks and tildes; the latter is used to indicate that the
         *  dialer need to wait for a dial tone.</p>
         *
         *  @param  countryCode The country code; can be empty, but will never
         *      be {@null}.
         *  @param  trunkCode   The trunk code; can be empty, but will never be
         *      {@null}.
         *  @param  subscriberCode  The subscriber code.
         *  @param  extensionCode   The extension code; can be empty, but will
         *      never be {@null}.
         *  @param  dialThroughPossible {@true} if the extension code can be
         *      dialled directly, {@false} if not or if no extension code is
         *      provided.
         */
        public void dial( final char [] countryCode, final char [] trunkCode, final char [] subscriberCode, final char [] extensionCode, final boolean dialThroughPossible );
    }
    //  interface Dialer

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The pattern for a code group: {@value}.}</p>
     */
    public static final String PATTERN_Code = "\\{(.*?)}";

    /**
     *  <p>{@summary The pattern for a country code: {@value}.}</p>
     */
    public static final String PATTERN_CountryCode = "[1-9][0-9]{0,2}";

    /**
     *  <p>{@summary The pattern for an extension code: {@value}.}</p>
     */
    public static final String PATTERN_ExtensionCode = "[*#~0-9]{1,5}";

    /**
     *  <p>{@summary The pattern for a subscriber code: {@value}.}</p>
     */
    public static final String PATTERN_SubscriberCode = "[*#~0-9]{1,10}";

    /**
     *  <p>{@summary The pattern for a trunk code: {@value}.}</p>
     */
    public static final String PATTERN_TrunkCode = "[0-9]{1,7}";

    /**
     *  <p>{@summary The pattern for the phone number part of an URI:
     *  {@value}.}</p>
     */
    public static final String PATTERN_URI_PHONE_NUMBER = "(?:\\+([0-9]{1,3})-)?(?:([0-9]+)-)?([*#~0-9]+)(?:-([*#~0-9]+))?";

    /**
     *  <p>{@summary The pattern for a vanity code: {@value}.}</p>
     */
    public static final String PATTERN_VanityCode = "[#*A-Z0-9][+#*A-Z0-9]{1,9}";

    /**
     *  <p>{@summary The prefix {@value} as used by the URI.}</p>
     */
    public static final String PREFIX_EXT_URI = ";ext=";

    /**
     *  <p>{@summary The prefix {@value} as used by the ITU-T E.123
     *  format.}</p>
     */
    public static final String PREFIX_EXT_E123 = "ext:";

    /**
     *  <p>{@summary The prefix {@value}.}</p>
     */
    public static final String PREFIX_CONTEXT = ";phone-context=";

        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The international prefix (the country code).}</p>
     *
     *  @serial
     */
    private final String m_CountryCode;

    /**
     *  <p>{@summary The flag that indicates whether a dial-through is
     *  possible.}</p>
     *
     *  @serial
     */
    private final boolean m_DialThroughPossible;

    /**
     *  <p>{@summary The extension code.}</p>
     *
     *  @serial
     */
    private final String m_ExtensionCode;

    /**
     *  <p>{@summary The context.}</p>
     *
     *  @serial
     */
    private final String m_PhoneContext;

    /**
     *  <p>{@summary The subscriber code.}</p>
     *
     *  @serial
     */
    private final String m_SubscriberCode;

    /**
     *  <p>{@summary The trunk code (the regional prefix).}</p>
     *
     *  @serial
     */
    private final String m_TrunkCode;

    /**
     *  <p>{@summary The vanity code.}</p>
     *
     *  @serial
     */
    private final String m_VanityCode;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The pattern for a code group.}</p>
     */
    private static final Pattern m_CodePattern;

    /**
     *  <p>{@summary The pattern for the country code validation.}</p>
     */
    private static final Pattern m_CountryCodePattern;

    /**
     *  <p>{@summary The pattern that is used for the decomposition of an ITU-T
     *  E.123 formatted phone number.}</p>
     */
    private static final Pattern m_E123Pattern;

    /**
     *  <p>{@summary The pattern for the extension code validation.}</p>
     */
    private static final Pattern m_ExtensionCodePattern;

    /**
     *  <p>{@summary The pattern that is used for the decomposition of an ITU-T
     *  E.123 formatted phone number.}</p>
     */
    public static final String PATTERN_E123;

    /**
     *  <p>{@summary The pattern for the subscriber code validation.}</p>
     */
    private static final Pattern m_SubscriberCodePattern;

    /**
     *  <p>{@summary The pattern for the trunk code validation.}</p>
     */
    private static final Pattern m_TrunkCodePattern;

    /**
     *  <p>{@summary The pattern for the URI phone number decomposition.}</p>
     */
    private static final Pattern m_URIPhoneNumberPattern;

    /**
     *  <p>{@summary The pattern for the vanity code validation.}</p>
     */
    private static final Pattern m_VanityCodePattern;

    static
    {
        PATTERN_E123 = "(?:\\+(?<CountryCode>" + PATTERN_CountryCode + ") +)?(?:(?<TrunkCode>" + PATTERN_TrunkCode + ") +)?(?:(?<SubscriberCode>" + PATTERN_SubscriberCode + ")|(?<VanityCode>" + PATTERN_VanityCode + "))(:? +(?<ExtensionCode>(?:" + PREFIX_EXT_E123 + ")?" + PATTERN_ExtensionCode + "))?";
        try
        {
            m_E123Pattern = compile( PATTERN_E123 );
            m_CodePattern = compile( PATTERN_Code );
            m_CountryCodePattern = compile( PATTERN_CountryCode );
            m_ExtensionCodePattern = compile( PATTERN_ExtensionCode );
            m_SubscriberCodePattern = compile( PATTERN_SubscriberCode );
            m_TrunkCodePattern = compile( PATTERN_TrunkCode );
            m_URIPhoneNumberPattern = compile( PATTERN_URI_PHONE_NUMBER );
            m_VanityCodePattern = compile( PATTERN_VanityCode );
        }
        catch( final PatternSyntaxException e )
        {
            throw new ExceptionInInitializerError( e );
        }
    }
        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  countryCode The country code; can be {@null},
     *  @param  trunkCode   The trunk code; can be {@null}.
     *  @param  subscriberCode  The subscriber code.
     *  @param  extensionCode   The extension code; can be {@null}.
     *  @param  dialThroughPossible {@true} if the extension code can be
     *      dialled directly, {@false} if not or if no extension code is
     *      provided.
     *  @param  vanityCode  The vanity code; can be {@null}.
     *  @param  phoneContext    The phone context; can be {@null}.
     */
    private PhoneNumber( final String countryCode, final String trunkCode, final String subscriberCode, final String extensionCode, final boolean dialThroughPossible, final String vanityCode, final String phoneContext )
    {
        m_CountryCode = requireValidArgument( countryCode, "countryCode", PhoneNumber::isValidCountryCode, (_,v) -> "Not a valid Country Code: %s".formatted( v ) );
        m_TrunkCode = requireValidArgument( trunkCode, "trunkCode", PhoneNumber::isValidTrunkCode, (_,v) -> "Not a valid Trunk Code: %s".formatted( v ) );
        m_SubscriberCode = requireValidNonNullArgument( subscriberCode, "subscriberCode", PhoneNumber::isValidSubscriberCode, (_,v) -> "Not a valid Subscriber Code: %s".formatted( v ) );
        m_ExtensionCode = requireValidArgument( extensionCode, "extensionCode", PhoneNumber::isValidExtensionCode, (_,v) -> "Not a valid Extension Code: %s".formatted( v ) );
        m_DialThroughPossible = nonNull( m_ExtensionCode ) && dialThroughPossible;
        m_VanityCode = requireValidArgument( vanityCode, "vanityCode", PhoneNumber::isValidVanityCode, (_,v) -> "Not a valid Vanity Code: %s".formatted( v ) );
        m_PhoneContext = nonNull( phoneContext )
            ? phoneContext
            : isNull( m_CountryCode ) && isNull( m_TrunkCode )
                ? "local"
                : isNull( m_CountryCode )
                    ? "national"
                    : null;
    }   //  PhoneNumber()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Dials this phone number.}</p>
     *
     *  @param  dialer  The dialer.
     */
    @SuppressWarnings( "ZeroLengthArrayAllocation" )
    public final void dial( final Dialer dialer )
    {
        final var countryCode = getCountryCode().map( String::toCharArray ).orElse( new char [0] );
        final var trunkCode = getTrunkCode().map( String::toCharArray ).orElse( new char [0] );
        final var subscriberCode = getSubscriberCode().toCharArray();
        final var extensionCode = getExtensionCode().map( String::toCharArray ).orElse( new char [0] );
        requireNonNullArgument( dialer, "dialer" ).dial( countryCode, trunkCode, subscriberCode, extensionCode, m_DialThroughPossible );
    }   //  dial()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean equals( final Object o )
    {
        var retValue = (this == o);
        if( !retValue && o instanceof final PhoneNumber other )
        {
            //noinspection OverlyComplexBooleanExpression
            retValue = Objects.equals( m_CountryCode, other.m_CountryCode )
                && Objects.equals( m_TrunkCode, other.m_TrunkCode )
                && Objects.equals( m_SubscriberCode, other.m_SubscriberCode )
                && Objects.equals( m_ExtensionCode, other.m_ExtensionCode )
                && Objects.equals( m_VanityCode, other.m_VanityCode )
                && m_DialThroughPossible == other.m_DialThroughPossible;
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  equals()

    /**
     *  <p>{@summary Returns the formatted (&quot;pretty printed&quot;)
     *  phone number.}</p>
     *
     *  @return The formatted phone number.
     */
    public final String formatted()
    {
        return formatted( false );
    }   //  formatted()

    /**
     *  <p>{@summary Returns the formatted (&quot;pretty printed&quot;)
     *  phone number.}</p>
     *
     *  @param  showVanityCode  If {@true} this flag indicates that the vanity
     *      code should be used to build the output, as long it is available.
     *      {@false} indicates that the subscriber code should be used.
     *  @return The formatted phone number.
     */
    public final String formatted( final boolean showVanityCode )
    {
        final var buffer = new StringBuilder();
        formatTo( new Formatter( buffer ), showVanityCode ? ALTERNATE : 0, 0, 0 );
        final var retValue = buffer.toString();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  formatted()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final void formatTo( final Formatter formatter, final int flags, final int width, final int precision )
    {
        final var buffer = new StringJoiner( " " );
        getCountryCode().map( "+"::concat ).ifPresent( buffer::add );
        getTrunkCode().ifPresent( buffer::add );
        if( (flags & ALTERNATE) != 0 )
        {
            getVanityCode().ifPresentOrElse( buffer::add, () -> buffer.add( getSubscriberCode() ) );
        }
        else
        {
            buffer.add( getSubscriberCode() );
        }
        getExtensionCode().map( code -> (isDialThroughPossible() ? EMPTY_STRING : PREFIX_EXT_E123 ).concat( code ) )
            .ifPresent( buffer::add );

        formatter.format( pad( buffer.toString(), width, ' ', (flags & LEFT_JUSTIFY) != 0 ? PADDING_RIGHT : PADDING_LEFT, false ) );
    }   //  formatTo()

    /**
     *  <p>{@summary Returns the country code for this phone number.}</p>
     *
     *  @return An instance of
     *      {@link Optional}
     *      that holds the country code without the leading plus sign.
     */
    public final Optional<String> getCountryCode() { return Optional.ofNullable( m_CountryCode ); }

    /**
     *  <p>{@summary Returns the regular expression that is used to parse a
     *  phone number in the ITU-T E.123 format.}</p>
     *
     *  @return The regular expression.
     */
    public static final String getE123Pattern() { return PATTERN_E123; }

    /**
     *  <p>{@summary Returns the extension code for this phone number.}</p>
     *
     *  @return An instance of
     *      {@link Optional}
     *      that holds the extension code.
     */
    public final Optional<String> getExtensionCode() { return Optional.ofNullable( m_ExtensionCode ); }

    /**
     *  <p>{@summary Returns the subscriber code for this phone number.}</p>
     *
     *  @return The subscriber code.
     */
    public final String getSubscriberCode() { return m_SubscriberCode; }

    /**
     *  <p>{@summary Returns the phone context for this phone number.}</p>
     *
     *  @return An instance of
     *      {@link Optional}
     *      that holds the context.
     */
    public final Optional<String> getPhoneContext() { return Optional.ofNullable( m_PhoneContext ); }

    /**
     *  <p>{@summary Returns the trunk code for this phone number.}</p>
     *
     *  @return An instance of
     *      {@link Optional}
     *      that holds the trunk code.
     */
    public final Optional<String> getTrunkCode() { return Optional.ofNullable( m_TrunkCode ); }

    /**
     *  <p>{@summary Provides an instance of
     *  {@link Predicate}
     *  that can be used to validate phone number strings.}</p>
     *  <p>The Predicate's
     *  {@link Predicate#test(Object) test()}
     *  method returns {@true} for a given phone number if it matches the
     *  respective
     *  {@linkplain #getE123Pattern() pattern},
     *  {@false} otherwise.</p>
     *
     *  @return The predicate instance.
     */
    public static final Predicate<String> getValidationPredicate() { return m_E123Pattern.asMatchPredicate(); }

    /**
     *  <p>{@summary Returns the vanity code for this phone number.}</p>
     *
     *  @return An instance of
     *      {@link Optional}
     *      that holds the vanity code.
     */
    public final Optional<String> getVanityCode() { return Optional.ofNullable( m_VanityCode ); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final int hashCode() { return hash( m_CountryCode, m_TrunkCode, m_SubscriberCode, m_ExtensionCode, m_DialThroughPossible, m_VanityCode ); }

    /**
     *  <p>{@summary Returns the flag that indicates whether an extension can
     *  be directly dialled.}</p>
     *
     *  @return {@true} if the extension can be directly dialled, {@false} if
     *      not or if there is no extension.
     */
    public final boolean isDialThroughPossible() { return m_DialThroughPossible; }

    /**
     *  <p>{@summary Checks whether the given phone number is valid according
     *  to the ITU-T E.123 format specification.}</p>
     *
     *  @param  phoneNumber The phone number to validate.
     *  @return {@true} if the phone number is valid, {@false} otherwise.
     *  @throws IllegalArgumentException    The given phone number is {@null}.
     */
    public static final boolean isValid( final String phoneNumber )
    {
        final var retValue = getValidationPredicate().test( requireNonNullArgument( phoneNumber, "phoneNumber" ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValid()

    /**
     *  <p>{@summary Validates the country code.}</p>
     *  <p>A valid country code has one to three digits without a leading
     *  zero.</p>
     *
     *  @param  countryCode The country code to validate.
     *  @return {@true} if the given country code is valid, {@false} otherwise.
     *
     *  @see #PATTERN_CountryCode
     */
    private static final boolean isValidCountryCode( final String countryCode )
    {
        final var retValue = isNull( countryCode) || m_CountryCodePattern.matcher( countryCode ).matches();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValidCountryCode()

    /**
     *  <p>{@summary Validates the extension code.}</p>
     *  <p>A valid extension code has one to five digits, tildes, asterisks or
     *  hashtags.</p>
     *
     *  @param  extensionCode   The extension code to validate.
     *  @return {@true} if the given extension code is valid, {@false}
     *      otherwise.
     *
     *  @see #PATTERN_ExtensionCode
     */
    private static final boolean isValidExtensionCode( final String extensionCode )
    {
        final var retValue = isNull( extensionCode) || m_ExtensionCodePattern.matcher( extensionCode ).matches();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValidExtensionCode()

    /**
     *  <p>{@summary Validates the subscriber code.}</p>
     *  <p>A valid subscriber code has one to eight digits, tildes, asterisks
     *  or hashtags.</p>
     *
     *  @param  subscriberCode  The subscriber code to validate.
     *  @return {@true} if the given subscriber code is valid, {@false}
     *      otherwise.
     *
     *  @see #PATTERN_SubscriberCode
     */
    private static final boolean isValidSubscriberCode( final String subscriberCode )
    {
        final var retValue = m_SubscriberCodePattern.matcher( requireNonNullArgument( subscriberCode, "subscriberCode" ) ).matches();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValidSubscriberCode()

    /**
     *  <p>{@summary Validates the trunk code.}</p>
     *  <p>A valid subscriber code has one to seven digits.</p>
     *
     *  @param  trunkCode   The trunk code to validate.
     *  @return {@true} if the given trunk code is valid, {@false} otherwise.
     *
     *  @see #PATTERN_TrunkCode
     */
    private static final boolean isValidTrunkCode( final String trunkCode )
    {
        final var retValue = isNull( trunkCode ) || m_TrunkCodePattern.matcher( trunkCode ).matches();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValidTrunkCode()

    /**
     *  <p>{@summary Validates the vanity code.}</p>
     *  <p>For the definition of a valid vanity code refer to
     *  {@link #translateVanityCode(String)}.</p>
     *
     *  @param  vanityCode   The vanity code to validate.
     *  @return {@true} if the given vanity code is valid, {@false} otherwise.
     *
     *  @see #PATTERN_VanityCode
     */
    private static final boolean isValidVanityCode( final String vanityCode )
    {
        final var retValue = isNull( vanityCode ) || m_VanityCodePattern.matcher( requireNonNullArgument( vanityCode, "vanityCode" ) ).matches();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  isValidVanityCode()

    /**
     *  <p>{@summary Creates a {@class} instance from the given
     *  components.}</p>
     *
     *  @param  countryCode The country code; can be {@null},
     *  @param  trunkCode   The trunk code; can be {@null}.
     *  @param  subscriberCode  The subscriber code or a vanity code.
     *  @param  extensionCode   The extension code; can be {@null}. Must be
     *      prefixed with
     *      {@value #PREFIX_EXT_E123}
     *      if it cannot be dialled.
     *  @return The new {@class} instance.
     *  @throws IllegalArgumentException    One of the arguments is not valid
     *      for a phone number.
     */
    public static final PhoneNumber of( final String countryCode, final String trunkCode, final String subscriberCode, final String extensionCode ) throws IllegalArgumentException
    {
        final boolean dialThroughPossible;
        final String effectiveExtensionCode;
        final String effectiveSubscriberCode;
        final String vanityCode;

        if( !isValidSubscriberCode( requireNotBlankArgument( subscriberCode, "subscriberCode" ) )
          && isValidExtensionCode( subscriberCode ) )
        {
            vanityCode = subscriberCode;
            effectiveSubscriberCode = translateVanityCode( vanityCode );
        }
        else
        {
            //noinspection AssignmentToNull
            vanityCode = null;
            effectiveSubscriberCode = subscriberCode;
        }

        if( isEmptyOrBlank( extensionCode ) )
        {
            //noinspection AssignmentToNull
            effectiveExtensionCode = null;
            dialThroughPossible = false;
        }
        else
        {
            final var s = extensionCode.strip();
            if( s.startsWith( PREFIX_EXT_E123 ) )
            {
                effectiveExtensionCode = s.substring( PREFIX_EXT_E123.length() ).strip();
                dialThroughPossible = false;
            }
            else
            {
                effectiveExtensionCode = s;
                dialThroughPossible = true;
            }
        }
        final var retValue = new PhoneNumber( countryCode, trunkCode, effectiveSubscriberCode, effectiveExtensionCode, dialThroughPossible, vanityCode, null );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  of()

    /**
     *  <p>{@summary Parses the given string for a phone number.}</p>
     *  <p>This method takes two distinct formats as the source for a {@class}
     *  instance:</p>
     *  <ul>
     *      <li>The &quot;internal&quot; format that is returned by
     *      {@link #toString()}.</li>
     *      <li>The &quot;pretty printed&quot; that is mainly oriented at the
     *      rules defined in ITU-T E.123.</li>
     *  </ul>
     *  <p>The &quot;internal&quot; format groups the elements of a phone
     *  number by wrapping them with curly braces; that looks like this:</p>
     *  <code>*{49}{231}{123456}{ext:123}{1ADGJM}{international}</code>
     *  <p>The sequence is:</p>
     *  <ol>
     *      <li>Country Code – can be empty</li>
     *      <li>Trunk Code – can be empty</li>
     *      <li>Subscriber Code – mandatory</li>
     *      <li>Extension Code – can be empty; the prefix
     *          {@value #PREFIX_EXT_E123}
     *          is required if the extension cannot be dialled directly.</li>
     *      <li>Vanity Code – can be empty; if provided it must match the
     *          subscriber code.</li>
     *      <li>Phone Context – can be empty, but must be provided if no
     *          country code is provided (in that case, the value is usually
     *          {@code national}; if the trunk code is empty, too, the usual
     *          value is {@code local}).</li>
     *  </ol>
     *  <p>The leading asterisk is used to distinguish the two formats.</p>
     *
     *  @param  phoneNumber The phone number string.
     *  @return The {@class} instance.
     *  @throws IllegalArgumentException    The format of the phone number is
     *      invalid.
     */
    public static final PhoneNumber parse( final String phoneNumber )
    {
        final var retValue = requireNotBlankArgument( phoneNumber, "phoneNumber" ).charAt( 0 ) == '*'
            ? parseInternal( phoneNumber.substring( 1 ) )
            : parseE123( phoneNumber );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  parse()

    /**
     *  <p>{@summary Parses the given URI for a phone number.}</p>
     *
     *  @param  phoneNumber The phone number URI.
     *  @return The {@class} instance.
     *  @throws IllegalArgumentException    The format of the phone number is
     *      invalid.
     */
    public static final PhoneNumber parse( final URI phoneNumber ) throws IllegalArgumentException
    {
        if( !"tel".equals( requireNonNullArgument( phoneNumber, "phoneNumber" ).getScheme() ) )
        {
            throw new IllegalArgumentException( "URI has invalid scheme for phone number: %s".formatted( phoneNumber.getScheme() ) );
        }

        String countryCode = null;
        String trunkCode = null;
        String subscriberCode = null;
        String extensionCode = null;
        final String vanityCode = null;
        String phoneContext = null;
        var dialThroughPossible = false;

        ParseLoop: for( final var schemeSpecificPart : splitString( phoneNumber.getSchemeSpecificPart(), ';' ) )
        {
            final var part = schemeSpecificPart.strip();
            if( part.startsWith( PREFIX_EXT_URI.substring( 1 ) ) )
            {
                if( isNull( extensionCode ) )
                {
                    //noinspection ConstantExpression
                    extensionCode = part.substring( PREFIX_EXT_URI.length() - 1 ).strip();
                }
                continue ParseLoop;
            }
            if( part.startsWith( PREFIX_CONTEXT.substring( 1 ) ) )
            {
                if( isNull( phoneContext ) )
                {
                    //noinspection ConstantExpression
                    phoneContext = part.substring( PREFIX_CONTEXT.length() - 1 ).strip();
                }
                continue ParseLoop;
            }
            final var matcher = m_URIPhoneNumberPattern.matcher( part );
            if( matcher.matches() )
            {
                countryCode = matcher.group( 1 );
                trunkCode = matcher.group( 2 );
                subscriberCode = matcher.group( 3 );
                if( isNull( extensionCode ) )
                {
                    extensionCode = matcher.group( 4 );
                    dialThroughPossible = nonNull( extensionCode );
                }
            }
        }   //  ParseLoop:

        final var retValue = new PhoneNumber( countryCode, trunkCode, subscriberCode, extensionCode, dialThroughPossible, vanityCode, phoneContext );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  parse()

    /**
     *  <p>{@summary Parses the ITU-T E.123 format to a phone number.}</p>
     *
     *  @param  phoneNumber The phone number string.
     *  @return The {@class} instance.
     */
    private static final PhoneNumber parseE123( final String phoneNumber )
    {
        final Function<String,String> emptyToNull = v -> isEmptyOrBlank( v ) ? null : v;

        final var matcher = m_E123Pattern.matcher( requireNonNullArgument( phoneNumber, "phoneNumber" ) );
        if( !matcher.matches() )
        {
            throw new IllegalArgumentException( """
                The phone number "%s" has an invalid format\
                """.formatted( phoneNumber ) );
        }
        final var countryCode = emptyToNull.apply( matcher.group( "CountryCode" ) );
        final var trunkCode = emptyToNull.apply( matcher.group( "TrunkCode" ) );
        final var vanityCode = emptyToNull.apply( matcher.group( "VanityCode" ) );
        final var subscriberCode = mapFromNull( emptyToNull.apply( matcher.group( "SubscriberCode" ) ), () -> nonNull( vanityCode ) ? translateVanityCode( vanityCode ) : null );
        final var extension = emptyToNull.apply( matcher.group( "ExtensionCode" ) );
        final String extensionCode;
        final boolean dialThroughPossible;
        if( nonNull( extension ) )
        {
            if( extension.startsWith( PREFIX_EXT_E123 ) )
            {
                extensionCode = extension.substring( PREFIX_EXT_E123.length() );
                dialThroughPossible = false;
            }
            else
            {
                extensionCode = extension;
                dialThroughPossible = true;
            }
        }
        else
        {
            //noinspection AssignmentToNull
            extensionCode = null;
            dialThroughPossible = false;
        }
        final var retValue = new PhoneNumber( countryCode, trunkCode, subscriberCode, extensionCode, dialThroughPossible, vanityCode, null );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  parseE123()

    /**
     *  <p>{@summary Parses the internal format to a phone number.}</p>
     *
     *  @param  phoneNumber The phone number string without the leading '*'.
     *  @return The {@class} instance.
     */
    @SuppressWarnings( {"OverlyComplexMethod", "ConstantExpression"} )
    private static final PhoneNumber parseInternal( final String phoneNumber )
    {
        final var matcher = m_CodePattern.matcher( requireNonNullArgument( phoneNumber, "phoneNumber" ) );
        var index = 0;
        String countryCode = null;
        String trunkCode = null;
        String subscriberCode = null;
        String extensionCode = null;
        String vanityCode = null;
        String phoneContext = null;
        var dialThroughPossible = false;

        ParseLoop: while( matcher.find() )
        {
            final var value = matcher.group( 1 ).strip();
            switch( index++ )
            {
                case 0 -> { if( isNotEmptyOrBlank( value ) ) countryCode = value; }
                case 1 -> { if( isNotEmptyOrBlank( value ) ) trunkCode = value; }
                case 2 -> { if( isNotEmptyOrBlank( value ) ) subscriberCode = value; }
                case 3 ->
                {
                    if( isNotEmptyOrBlank( value ) )
                    {
                        final int pos;
                        if( value.startsWith( PREFIX_EXT_E123 ) )
                        {
                            dialThroughPossible = false;
                            pos = PREFIX_EXT_E123.length();
                        }
                        else
                        {
                            dialThroughPossible = true;
                            pos = 0;
                        }
                        extensionCode = value.substring( pos );
                    }
                }
                case 4 -> { if( isNotEmptyOrBlank( value ) ) vanityCode = value; }
                case 5 -> { if( isNotEmptyOrBlank( value ) ) phoneContext = value; }
                default -> throw new IllegalArgumentException( """
                    Invalid format for a phone number: *%s\
                    """.formatted( phoneNumber ) );
            }
        }   //  ParseLoop:
        if( index < 6 ) throw new IllegalArgumentException( """
                    Invalid format for a phone number; at least one element is missing: *%s\
                    """.formatted( phoneNumber ) );
        final var retValue = new PhoneNumber( countryCode, trunkCode, subscriberCode, extensionCode, dialThroughPossible, vanityCode, phoneContext );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  parseInternal()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString()
    {
        final var buffer = new StringJoiner( "}{", "*{", "}" );
        final Runnable emptyAction = () -> buffer.add( EMPTY_STRING );
        getCountryCode().ifPresentOrElse( buffer::add, emptyAction );
        getTrunkCode().ifPresentOrElse( buffer::add, emptyAction );
        buffer.add( getSubscriberCode() );
        getExtensionCode().map( code -> (isDialThroughPossible() ? EMPTY_STRING : PREFIX_EXT_E123).concat( code ) )
            .ifPresentOrElse( buffer::add , emptyAction );
        getVanityCode().ifPresentOrElse( buffer::add, emptyAction );
        getPhoneContext().ifPresentOrElse( buffer::add, emptyAction );

        final var retValue = buffer.toString();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Returns this phone number as an
     *  {@link URI}
     *  according to RFC 3966.}</p>
     *
     *  @return The URI that represents this phone number.
     */
    public final URI toURI()
    {
        final var buffer = new StringBuilder( "tel:" );
        getCountryCode().map( "+%s-"::formatted ).ifPresent( buffer::append );
        getTrunkCode().map( "%s-"::formatted ).ifPresent( buffer::append );
        buffer.append( getSubscriberCode() );
        getExtensionCode().map( code -> (isDialThroughPossible() ? "-" : PREFIX_EXT_URI).concat( code ) )
            .ifPresent( buffer::append );
        getPhoneContext().map( PREFIX_CONTEXT::concat ).ifPresent( buffer::append );

        final var retValue = URI.create( buffer.toString() );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toURI()

    /**
     *  <p>{@summary Translates the vanity code to a phone number.}</p>
     *  <p>A vanity code may have only the digits 0 to 9, the uppercase letters
     *  A to Z, the plus sign, the hashcode and the asterisk.</p>
     *  <p>The translation is based on the layout of a telephone keypad as
     *  defined in ITU-T E.161.</p>
     *  {@ignore
     *  <pre><code>
     *           ┌─────────┬─────────┬─────────┐
     *           │    1    │    2    │    3    │
     *           │         │  A B C  │  D E F  │
     *           ├─────────┼─────────┼─────────┤
     *           │    4    │    5    │    6    │
     *           │  G H I  │  J K L  │  M N O  │
     *           ├─────────┼─────────┼─────────┤
     *           │    7    │    8    │    9    │
     *           │ P Q R S │  T U V  │ W X Y Z │
     *           ├─────────┼─────────┼─────────┤
     *           │    *    │    0    │    #    │
     *           │         │    +    │         │
     *           └─────────┴─────────┴─────────┘
     *  </code></pre>}
     *  {@image doc-files/PhoneKeypad.svg}
     *
     *  @param  vanityCode  The vanity code to translate.
     *  @return The phone number that results from the vanity code.
     *  @throws IllegalArgumentException    The given vanity code contains an
     *      invalid character, is {@null} or empty.
     */
    @SuppressWarnings( "OverlyComplexMethod" )
    public static final String translateVanityCode( final String vanityCode )
    {
        final var buffer = new StringBuilder();
        for( final var c : requireNotEmptyArgument( vanityCode, "vanityCode" ).toCharArray() )
        {
            //noinspection SwitchStatementWithTooManyBranches
            buffer.append( switch( c )
            {
                case '+', '0' -> '0';
                case '1' -> '1';
                case 'A', 'B', 'C', '2' -> '2';
                case 'D', 'E', 'F', '3' -> '3';
                case 'G', 'H', 'I', '4' -> '4';
                case 'J', 'K', 'L', '5' -> '5';
                case 'M', 'N', 'O', '6' -> '6';
                case 'P', 'Q', 'R', 'S', '7' -> '7';
                case 'T', 'U', 'V', '8' -> '8';
                case 'W', 'X', 'Y', 'Z', '9' -> '9';
                case '#' -> '#';
                case '*' -> '*';
                default -> throw new IllegalArgumentException( """
                    Invalid character in Vanity Code "%s": %C\
                    """.formatted( vanityCode, c ) );
            });
        }
        final var retValue = buffer.toString();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //   translateVanityCode()
}
//  class PhoneNumber

/*
 *  End of File
 */