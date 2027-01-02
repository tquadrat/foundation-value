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

import static java.lang.System.getProperty;
import static java.util.Locale.ROOT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.value.IBAN.IBAN_PARAMS_LOCATION;
import static org.tquadrat.foundation.value.IBAN.getReleaseDate;
import static org.tquadrat.foundation.value.IBAN.getReleaseNumber;
import static org.tquadrat.foundation.value.IBAN.isValid;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.testutil.TestBaseClass;
import org.tquadrat.foundation.value.IBAN.InvalidIBANFormatException;
import org.tquadrat.foundation.value.IBAN.UnsupportedCountryException;

/**
 *  <p>{@summary Some tests for the class
 *  {@link IBAN}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestIBAN.java 1325 2026-12-07 10:43:12Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestIBAN.java 1325 2026-12-07 10:43:12Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestIIBAN" )
public class TestIBAN extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  Some tests for
     *  {@link IBAN#getReleaseDate()}
     *  and
     *  {@link IBAN#getReleaseNumber()}.
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testIBAN_GetRelease() throws Exception
    {
        skipThreadTest();

        //noinspection AccessOfSystemProperties
        if( isNull( getProperty( IBAN_PARAMS_LOCATION ) ) )
        {
            assertEquals( Integer.toString( 103 ), getReleaseNumber() );
            assertEquals( LocalDate.parse( "2026-09-17" ), getReleaseDate() );
        }
    }   //  testIBAN_GetRelease()

    /**
     *  Some tests for
     *  {@link IBAN}.
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testIBAN_Instance() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new IBAN( null ) );
        assertThrows( EmptyArgumentException.class, () -> new IBAN( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> new IBAN( " " ) );
        assertThrowsExactly( IllegalArgumentException.class, () -> new IBAN( "YY12345678901234567890" ) );
        assertThrows( UnsupportedCountryException.class, () -> new IBAN( "US12345678901234567890" ) );
        assertThrows( InvalidIBANFormatException.class, () -> new IBAN( "DE89 3704 0044 0532 0130 01" ) );

        final var accountNumber = "DE89 3704 0044 0532 0130 00";
        final var candidate = new IBAN( accountNumber.replace( " ", "" ).toLowerCase( ROOT ) );
        assertNotNull( candidate );
        assertEquals( accountNumber, "%s".formatted( candidate ) );
        assertEquals( accountNumber.replace( " ", "" ).toUpperCase( ROOT ), candidate.toString() );
        assertEquals( new IBAN( accountNumber ), candidate );

        assertTrue( isValid( "%#s".formatted( candidate ) ) );
    }   //  testIBAN_Instance()

    /**
     *  Some tests for
     *  {@link IBAN#isValid(String)}.
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testIBAN_IsValid() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> isValid( null ) );
        assertThrows( EmptyArgumentException.class, () -> isValid( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> isValid( " " ) );

        assertTrue( isValid( "DE89 3704 0044 0532 0130 00" ) ); // true
        assertFalse( isValid( "DE89 3704 0044 0532 0130 01" ) ); // false
    }   //  testIBAN_IsValid()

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

        assertTrue( StringConverter.forClass( IBAN.class ).isPresent() );
    }   //  testRetrieveStringConverter()
}
//  class TestIBAN

/*
 *  End of File
 */