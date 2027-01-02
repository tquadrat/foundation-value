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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.util.StringUtils.isNotEmptyOrBlank;
import static org.tquadrat.foundation.value.EmailAddress.isValid;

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
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.testutil.TestBaseClass;
import jakarta.mail.internet.InternetAddress;

/**
 *  <p>{@summary Some tests for
 *  {@link EmailAddress}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestEmailAddress.java 1337 2026-12-13 16:04:22Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestEmailAddress.java 1337 2026-12-13 16:04:22Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestEmailAddress" )
public class TestEmailAddress extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Creates a bunch of email addresses for testing.}</p>
     *
     *  @return A stream of email addresses.
     */
    public static Stream<Arguments> emailAddressProvider()
    {
        @SuppressWarnings( "SpellCheckingInspection" )
        final var retValue = Stream.of(
            arguments( "a.b@c.de", true ),
            arguments( "max.mustermann@domain", false ),
            arguments( "max.mustermann@.de", false ),
            arguments( "max.mustermann@", false ),
            arguments( "max+newsletter@bücher.com", true),

            // gültig
            arguments( "simple@example.com", true ),
            arguments( "very.common@example.com", true ),
            arguments( "FirstName.LastName@example.com", true ),
            arguments( "user+tag@example.com", true ),
            arguments( "user_name@example.com", true ),
            arguments( "user-name@example.com", true ),
            arguments( "x@example.com", true ),
            arguments( "1234567890@example.com", true ),
            arguments( "user@sub.example.com", true ),
            arguments( "user@a.b.c.example.co.uk", true ),
            arguments( "user@example-domain.com", true ),
            arguments( "user@123.example.com", true ),
            arguments( "user@xn--bcher-kva.example", true ),
            arguments( "!#$%&'*+/=?^_`{|}~-@example.com", true ),
            arguments( "a.b.c.d@example.com", true ),
            arguments( "UPPERCASE@EXAMPLE.COM", true ),
            arguments( "user@example.museum", true ),
            arguments( "o'brien@example.com", true ),
            arguments( "user.name+tag+sorting@example.com", true ),
            arguments( "a@b.co", true ),
            arguments( "thomas@tquadrat.org", true ),
            arguments( "user@mail-server.example.de", true ),
            arguments( "a1b2c3@example.com", true ),
            arguments( "user@example.info", true ),
            arguments( "test.email-with-dash@example.com", true ),
            arguments( " user@example.com", true ), // leading blank does not harm
            arguments( " user@example.com ", true ), // leading and trailing blank does not harm
            arguments( "user@example.com ", true ), // trailing blank does not harm

            // ungültig
            arguments( "", false ),
            arguments( "plainaddress", false ),
            arguments( "@example.com", false ),
            arguments( "user@", false ),
            arguments( "user@@example.com", false ),
            arguments( "user@example@example.com", false ),
            arguments( "user.@example.com", false ),
            arguments( ".user@example.com", false ),
            arguments( "user..name@example.com", false ),
            arguments( "user name@example.com", false ),
            arguments( "user@exam ple.com", false ),
            arguments( "user@-example.com", false ),
            arguments( "user@example-.com", false ),
            arguments( "user@example..com", false ),
            arguments( "user@.example.com", false ),
            arguments( "user@example", false ),
            arguments( "user@example.123", false ),
            arguments( "user@exa_mple.com", false ),
            arguments( "user@exam!ple.com", false ),
            arguments( "a\"b(c)d,e:f;g<h>i[j\\k]l@example.com", false ),
            arguments( "user,name@example.com", false ),
            arguments( "<user@example.com>", false ),
            arguments( "mailto:user@example.com", false ),
            arguments( "a".repeat( 65 ) + "@example.com", false ),
            arguments( "user @example.com", false ),
            arguments( "user@ example.com", false ),
            arguments( "user @ example.com", false ),
            arguments( "us er@example.com", false ),
            arguments( "user@exam ple.com", false ),

            arguments( "thomas.thrien@tquadrat.org", true )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  emailAddressProvider()

    /**
     *  <p>{@summary Some tests for the methods in class
     *  {@link EmailAddress}.}</p>
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @Test
    final void testConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new EmailAddress( null ) );
        assertThrows( EmptyArgumentException.class, () -> new EmailAddress( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> new EmailAddress( " " ) );
    }   //  testConstructor()

    /**
     *  <p>{@summary Some tests for the methods in class
     *  {@link EmailAddress}.}</p>
     *
     *  @param  emailAddress    The email address.
     *  @param  flag    {@true} if the email address is valid, {@false}
     *      otherwise.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "emailAddressProvider" )
    final void testEmailAddress( final String emailAddress, final boolean flag ) throws Exception
    {
        skipThreadTest();

        if( isNotEmptyOrBlank( emailAddress ) ) // Blank or empty values cause an exception that we do not want here.
        {
            assertEquals( flag, isValid( emailAddress ) );
        }

        if( flag )
        {
            final var candidate = assertDoesNotThrow( () -> new EmailAddress( emailAddress ) );
            assertNotNull( candidate );
            assertEquals( candidate.emailAddress(), candidate.toString() );


            assertTrue( isValid( candidate.toASCIIString() ) );

            assertDoesNotThrow( () -> InternetAddress.parse( emailAddress, true ) );

            assertDoesNotThrow( () -> InternetAddress.parse( candidate.toString(), true ) );
            assertDoesNotThrow( () -> InternetAddress.parse( candidate.stripPlusTag().toString(), true ) );
            assertDoesNotThrow( () -> InternetAddress.parse( candidate.toASCIIString(), true ) );
            assertDoesNotThrow( () -> InternetAddress.parse( candidate.stripPlusTag().toASCIIString(), true ) );
        }
        else
        {
            assertThrows( IllegalArgumentException.class, () -> new EmailAddress( emailAddress ) );
        }
    }   //  testConstructor()

    /**
     *  <p>{@summary Some tests for the method
     *  {@link EmailAddress#isValid(String)}.}</p>
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @Test
    final void testIsValid() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> isValid( null ) );
        assertThrows( EmptyArgumentException.class, () -> isValid( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> isValid( " " ) );
    }   //  testIsValid()

    /**
     *  <p>{@summary Tests to retrieve the
     *  {@link StringConverter}
     *  instance for the class under test.}</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @Test
    final void testRetrieveStringConverter() throws Exception
    {
        skipThreadTest();

        assertTrue( StringConverter.forClass( EmailAddress.class ).isPresent() );
    }   //  testRetrieveStringConverter()
}
//  class TestEmailAddress

/*
 *  End of File
 */