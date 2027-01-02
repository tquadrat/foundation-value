/*
 * ============================================================================
 *  Copyright © 2002-2027 by Thomas Thrien.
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

import static java.util.Locale.ROOT;
import static java.util.regex.Pattern.compile;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.util.StringUtils.isNotEmptyOrBlank;
import static org.tquadrat.foundation.util.StringUtils.splitString;
import static org.tquadrat.foundation.value.PhoneNumber.PATTERN_E123;
import static org.tquadrat.foundation.value.PhoneNumber.PATTERN_URI_PHONE_NUMBER;
import static org.tquadrat.foundation.value.PhoneNumber.PREFIX_CONTEXT;
import static org.tquadrat.foundation.value.PhoneNumber.PREFIX_EXT_URI;
import static org.tquadrat.foundation.value.PhoneNumber.parse;
import static org.tquadrat.foundation.value.PhoneNumber.translateVanityCode;

import java.net.URI;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.testutil.TestBaseClass;
import org.tquadrat.foundation.value.PhoneNumber.Dialer;

/**
 *  <p>{@summary Some tests for the class
 *  {@link PhoneNumber}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestPhoneNumber.java 1331 2026-12-09 00:44:03Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestPhoneNumber.java 1331 2026-12-09 00:44:03Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestPhoneNumber" )
public class TestPhoneNumber extends TestBaseClass
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary An implementation of
     *  {@link Dialer}.}</p>
     */
    public static class TestDialer implements Dialer
    {
            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The phone number to verify.}</p>
         */
        private final PhoneNumber m_Candidate;

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>
         *
         *  @param  candidate   The phone number to verify.
         */
        public TestDialer( final PhoneNumber candidate )
        {
            m_Candidate = requireNonNullArgument( candidate, "candidate" );
        }   //  TestDialer()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        public final void dial( final char[] countryCode, final char[] trunkCode, final char[] subscriberCode, final char[] extensionCode, final boolean dialThroughPossible )
        {
            if( m_Candidate.getCountryCode().isPresent() )
            {
                assertNotEquals( 0, countryCode.length );
                assertEquals( new String( countryCode ), m_Candidate.getCountryCode().get() );
            }
            else
            {
                assertEquals( 0, countryCode.length );
            }

            if( m_Candidate.getTrunkCode().isPresent() )
            {
                assertNotEquals( 0, trunkCode.length );
                assertEquals( new String( trunkCode ), m_Candidate.getTrunkCode().get() );
            }
            else
            {
                assertEquals( 0, trunkCode.length );
            }

            assertNotEquals( 0, subscriberCode.length );
            assertEquals( new String( subscriberCode ), m_Candidate.getSubscriberCode() );

            if( m_Candidate.getExtensionCode().isPresent() )
            {
                assertNotEquals( 0, extensionCode.length );
                assertEquals( new String( extensionCode ), m_Candidate.getExtensionCode().get() );
            }
            else
            {
                assertEquals( 0, extensionCode.length );
            }

            assertEquals( dialThroughPossible, m_Candidate.isDialThroughPossible() );
        }   //  dial()
    }
    //  class TestDialer

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary A provider for URI with phone numbers.}</p>
     *
     *  @return A
     *      {@link Stream}
     *      of
     *      {@link URI}
     *      instances.
     *  @throws Exception   Something went wrong unexpectedly.
     *
     */
    public static final Stream<URI> uriProvider() throws Exception
    {
        final var builder = Stream.<URI>builder();
        builder.add( URI.create( "https://www.ibm.com" ).normalize() );

        builder.add( URI.create( "tel:+49-231-123456" ).normalize() );
        builder.add( URI.create( "tel:+49-231-123456-123" ).normalize() );
        builder.add( URI.create( "tel:+49-231-123456;ext=123" ).normalize() );
        builder.add( URI.create( "tel:0231-123456;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123456-123;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123456;ext=123;phone-context=national" ).normalize() );

        builder.add( URI.create( "tel:+49-231-~123456" ).normalize() );
        builder.add( URI.create( "tel:+49-231-123456-~123" ).normalize() );
        builder.add( URI.create( "tel:+49-231-~123456;ext=123" ).normalize() );
        builder.add( URI.create( "tel:0231-~123456;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123456-~123;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-~123456;ext=123;phone-context=national" ).normalize() );

        builder.add( URI.create( "tel:+49-231-*123456" ).normalize() );
        builder.add( URI.create( "tel:+49-231-*123456-123" ).normalize() );
        builder.add( URI.create( "tel:+49-231-123456;ext=*123" ).normalize() );
        builder.add( URI.create( "tel:0231-*123456;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123456-*123;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123456;ext=*123;phone-context=national" ).normalize() );

        builder.add( URI.create( "tel:+49-231-~123*456" ).normalize() );
        builder.add( URI.create( "tel:+49-231-123456-~12*3" ).normalize() );
        builder.add( URI.create( "tel:+49-231-~123*456;ext=123" ).normalize() );
        builder.add( URI.create( "tel:0231-~123*456;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-123*456-~123;phone-context=national" ).normalize() );
        builder.add( URI.create( "tel:0231-~123*456;ext=123;phone-context=national" ).normalize() );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  uriProvider()

    /**
     *  <p>{@summary A provider for phone numbers in the ITU-T E.123
     *  format.}</p>
     *
     *  @return A
     *      {@link Stream}
     *      of phone number strings.
     *  @throws Exception   Something went wrong unexpectedly.
     *
     */
    public static final Stream<Arguments> e123Provider() throws Exception
    {
        final var retValue = Stream.of(
            arguments( "+49", false ),
            arguments( " ", false ),
            arguments( EMPTY_STRING, false ),
            arguments( "+49 231 123456", true ),
            arguments( "0231 123456", true ),
            arguments( "123456", true ),
            arguments( "+49 231 TQUADRAT", true ),
            arguments( "+49 231 1TQUADRAT", true ),
            arguments( "0700 TQUADRAT", true ),
            arguments( "0700 1TQUADRAT", true ),
            arguments( "TQUADRAT", true ),
            arguments( "1TQUADRAT", true ),
            arguments( "+49 231 123456 123", true ),
            arguments( "0231 123456 123", true ),
            arguments( "123456 123", true ),
            arguments( "+49 231 TQUADRAT 123", true ),
            arguments( "0700 TQUADRAT 123", true ),
            arguments( "TQUADRAT 123", true ),
            arguments( "+49 231 123456 ext:123", true ),
            arguments( "0231 123456 ext:123", true ),
            arguments( "123456 ext:123", true ),
            arguments( "+49 231 TQUADRAT ext:123", true ),
            arguments( "0700 TQUADRAT ext:123", true ),
            arguments( "TQUADRAT ext:123", true ),
            arguments( "1+1", true )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  e123Provider()

    /**
     *  <p>{@summary A provider for URI with phone numbers.}</p>
     *
     *  @return A
     *      {@link Stream}
     *      of
     *      {@link URI}
     *      instances.
     *  @throws Exception   Something went wrong unexpectedly.
     *
     */
    public static final Stream<Arguments> vanityCodeProvider() throws Exception
    {
        final var retValue = Stream.of(
            arguments( " ", EMPTY_STRING, false ),
            arguments( EMPTY_STRING, EMPTY_STRING, false ),
            arguments( null, EMPTY_STRING, false ),
            arguments( "1*#", "1*#", true ),
            arguments( "0123456789", "0123456789", true ),
            arguments( "ABC", "222", true ),
            arguments( "abc", EMPTY_STRING, false ),
            arguments( "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "22233344455566677778889999", true ),
            arguments( "1+1", "101", true ),
            arguments( "TQUADRAT", "87823728", true ),
            arguments( "Wörterbuch", EMPTY_STRING, false ),
            arguments( "Wörterbuch".toUpperCase( ROOT ), EMPTY_STRING, false ),
            arguments( "Fußpilz", EMPTY_STRING, false ),
            arguments( "Fußpilz".toUpperCase( ROOT ), "38777459", true )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  vanityCodeProvider()

    /**
     *  Some tests for
     *  {@link PhoneNumber#parse(URI)}
     *  and
     *  {@link PhoneNumber#parse(String)}.
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @Test
    final void testParse() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> parse( (URI) null ) );
        assertThrows( NullArgumentException.class, () -> parse( (String) null ) );
        assertThrows( EmptyArgumentException.class, () -> parse( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> parse( " " ) );

        var candidate = parse( URI.create( "tel:+49-231-123456" ).normalize() );
        assertNotNull( candidate );
        assertEquals( "+49 231 123456", candidate.formatted() );
        assertEquals( "+49 231 123456", candidate.formatted( true ) );
        assertEquals( "*{49}{231}{123456}{}{}{}", candidate.toString() );
        assertEquals( parse( candidate.toString() ), candidate );
        var testDialer = new TestDialer( candidate );
        candidate.dial( testDialer );

        candidate = parse( URI.create( "tel:+49-231-123456-1234" ).normalize() );
        assertNotNull( candidate );
        assertEquals( "+49 231 123456 1234", candidate.formatted() );
        assertEquals( "+49 231 123456 1234", candidate.formatted( true ) );
        assertEquals( "*{49}{231}{123456}{1234}{}{}", candidate.toString() );
        assertEquals( parse( candidate.toString() ), candidate );
        testDialer = new TestDialer( candidate );
        candidate.dial( testDialer );

        candidate = parse( URI.create( "tel:+49-231-123456;ext=1234" ).normalize() );
        assertNotNull( candidate );
        assertEquals( "+49 231 123456 ext:1234", candidate.formatted() );
        assertEquals( "+49 231 123456 ext:1234", candidate.formatted( true ) );
        assertEquals( "*{49}{231}{123456}{ext:1234}{}{}", candidate.toString() );
        assertEquals( parse( candidate.toString() ), candidate );
        testDialer = new TestDialer( candidate );
        candidate.dial( testDialer );

        candidate = parse( URI.create( "tel:123456;phone-context=local" ).normalize() );
        assertNotNull( candidate );
        assertEquals( "123456", candidate.formatted() );
        assertEquals( "123456", candidate.formatted( true ) );
        assertEquals( "*{}{}{123456}{}{}{local}", candidate.toString() );
        assertEquals( parse( candidate.toString() ), candidate );
        testDialer = new TestDialer( candidate );
        candidate.dial( testDialer );
    }   //  testParse()

    /**
     *  Some tests for
     *  {@link PhoneNumber#parse(String)}.
     *
     *  @param  phoneNumber The phone number in ITU-T E.123 format.
     *  @param  isValid {@true} if the value is a valid phone number, otherwise
     *      {@false}.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "e123Provider" )
    final void testParseE123( final String phoneNumber, final boolean isValid ) throws Exception
    {
        skipThreadTest();

        if( isValid )
        {
            final var candidate = assertDoesNotThrow( () -> parse( phoneNumber ) );
            assertNotNull( candidate );
            assertEquals( phoneNumber, candidate.formatted( true ) );
        }
        else
        {
            assertThrows( IllegalArgumentException.class, () -> parse( phoneNumber ) );
        }

    }   //  testParseE123()

    /**
     *  Some tests for
     *  {@link PhoneNumber#parse(URI)}.
     *
     *  @param  phoneNumber The phone number as a URI.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "uriProvider" )
    final void testParseURI( final URI phoneNumber ) throws Exception
    {
        skipThreadTest();

        if( "tel".equals( phoneNumber.getScheme() ) )
        {
            final var candidate = parse( phoneNumber );
            assertNotNull( candidate );
            assertEquals( phoneNumber, candidate.toURI() );
            candidate.dial( new TestDialer( candidate ) );
            assertEquals( parse( candidate.toString() ), candidate );
        }
        else
        {
            assertThrows( IllegalArgumentException.class, () -> parse( phoneNumber ) );
        }
    }   //  testParseURI()

    /**
     *  Some tests for the regex pattern
     *  {@link PhoneNumber#PATTERN_E123}.
     *
     *  @param  phoneNumber The phone number.
     *  @param  isValid {@true} if the value is a valid phone number, otherwise
     *      {@false}.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "e123Provider" )
    final void testPattern( final String phoneNumber, final boolean isValid ) throws Exception
    {
        skipThreadTest();

        final var pattern = compile( PATTERN_E123 );
        final var matcher = pattern.matcher( phoneNumber );
        if( isValid )
        {
            assertTrue( matcher.matches() );
            final var groupCount = matcher.groupCount();
            assertEquals( 6, groupCount );
            final var namedGroups = matcher.namedGroups();
            assertNotNull( namedGroups );
            assertFalse( namedGroups.isEmpty() );
            assertTrue( isNotEmptyOrBlank( matcher.group( "SubscriberCode" ) ) || isNotEmptyOrBlank( matcher.group( "VanityCode" ) ) );
        }
        else
        {
            assertFalse( matcher.matches() );
        }

    }   //  testParsePattern()

    /**
     *  Some tests for the regex pattern
     *  {@value PhoneNumber#PATTERN_URI_PHONE_NUMBER}.
     *
     *  @param  phoneNumber The phone number as a URI.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "uriProvider" )
    final void testPattern( final URI phoneNumber ) throws Exception
    {
        skipThreadTest();

        final var pattern = compile( PATTERN_URI_PHONE_NUMBER );

        if( "tel".equals( phoneNumber.getScheme() ) )
        {
            for( final var schemeSpecificPart : splitString( phoneNumber.getSchemeSpecificPart(), ';' ) )
            {
                final var part = schemeSpecificPart.strip();
                if( part.startsWith( PREFIX_CONTEXT.substring( 1 ) ) ) continue;
                if( part.startsWith( PREFIX_EXT_URI.substring( 1 ) ) ) continue;
                final var matcher = pattern.matcher( part );
                assertTrue( matcher.matches() );
                @SuppressWarnings( "MismatchedReadAndWriteOfArray" )
                final var groups = new String [matcher.groupCount()];
                for( var i = 0; i < groups.length; ++i )
                {
                    groups [i] = matcher.group( i + 1 );
                }
                assertEquals( 4, groups.length );
            }
        }
    }   //  testParsePattern()

    /**
     *  Some tests for the method
     *  {@link PhoneNumber#translateVanityCode(String)}.
     *
     *  @param  vanityCode  The code to translate.
     *  @param  phoneNumber The resulting phone number.
     *  @param  isValid {@true} for an assert on equality, {@false} for an
     *      assert for a thrown exception.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "vanityCodeProvider" )
    final void testTranslateVanityCode( final String vanityCode, final String phoneNumber, final boolean isValid ) throws Exception
    {
        skipThreadTest();

        if( isValid )
        {
            assertEquals( phoneNumber, translateVanityCode( vanityCode ) );
        }
        else
        {
            assertThrows( IllegalArgumentException.class, () -> translateVanityCode( vanityCode ) );
        }
    }   //  testTranslateVanityCode()
}
//  class TestPhoneNumber

/*
 *  End of File
 */