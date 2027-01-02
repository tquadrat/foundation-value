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
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.TaxIDGerman.isValid;

import java.lang.reflect.Method;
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

/**
 *  <p>{@summary Some tests for the class
 *  {@link TaxIDGerman}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestTaxID.java 1332 2026-12-10 15:36:21Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestTaxID.java 1332 2026-12-10 15:36:21Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestTaxID" )
public class TestTaxID extends TestBaseClass
{
        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <>{@summary The method
     *  {@link TaxIDGerman#calculateCheckDigit(CharSequence)}.}</>
     */
    private static final Method m_CalculateCheckDigit;

    static
    {
        try
        {
            final var candidateClass = TaxIDGerman.class;
            m_CalculateCheckDigit = candidateClass.getDeclaredMethod( "calculateCheckDigit", CharSequence.class );
            m_CalculateCheckDigit.setAccessible( true );
        }
        catch( final NoSuchMethodException e )
        {
            throw new ExceptionInInitializerError( e );
        }
    }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Calculate the check digit for the tax id.}</p>
     *  <p>The calculation rule is &quot;ISO/IEC 7064 Mod 11, 10&quot;</p>
     *
     *  @param  taxID   The first ten digits of a tax id.
     *  @return The check digit.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    private static final int calculateCheckDigit( final CharSequence taxID ) throws Exception
    {
        final var result = m_CalculateCheckDigit.invoke( null, taxID );
        assertInstanceOf( Integer.class, result );
        final var retValue = ((Integer) result).intValue();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  calculateCheckDigit()

    /**
     *  <p>{@summary An argument provider for the check digit tests.}</p>
     *
     *  @return A stream of arguments.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    public static final Stream<Arguments> provideCheckDigitArguments() throws Exception
    {
        final var retValue = Stream.of(
            arguments( "1234567891", 1 ),
            arguments( "5332709864", 8 )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  provideCheckDigitArguments()

    /**
     *  <p>{@summary An argument provider for the validation and the generation
     *  tests.}</p>
     *
     *  @return A stream of arguments.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    public static final Stream<Arguments> provideTaxIDArguments() throws Exception
    {
        final var retValue = Stream.of(
            arguments( "12345678911", true ),
            arguments( "12 345 678 911", true ),
            arguments( "53327098648", true ),
            arguments( "53 327 098 648", true )
        );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  provideTaxIDArguments()()

    /**
     *  <p>{@summary Some tests for
     *  {@link TaxIDGerman#calculateCheckDigit(CharSequence)}.}</p>
     *
     *  @param  input   The input for the check digit calculation.
     *  @param  checkDigit  The check digit.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "provideCheckDigitArguments" )
    final void testCalculateCheckDigit( final CharSequence input, final int checkDigit ) throws Exception
    {
        skipThreadTest();

        assertEquals( checkDigit, calculateCheckDigit( input ) );
    }   //  testCalculateCheckDigit()

    /**
     *  <p>{@summary Some tests for the constructor of
     *  {@link TaxIDGerman}.}</p>
     *
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @Test
    final void testConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new TaxIDGerman( null ) );
        assertThrows( EmptyArgumentException.class, () -> new TaxIDGerman( EMPTY_STRING ) );
        assertThrows( BlankArgumentException.class, () -> new TaxIDGerman( " " ) );
    }   //  testConstructor()

    /**
     *  <p>{@summary Some tests for the constructor of
     *  {@link TaxIDGerman}.}</p>
     *
     *  @param  taxId   The tax id.
     *  @param  isValid {@true} if the id is valid, {@false} otherwise.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "provideTaxIDArguments")
    final void testConstructor( final String taxId, final boolean isValid ) throws Exception
    {
        skipThreadTest();

        if( isValid )
        {
            final var candidate = assertDoesNotThrow( () -> new TaxIDGerman( taxId ) );
            assertNotNull( candidate );
            assertInstanceOf( TaxIDGerman.class, candidate );
            if( taxId.length() == 11 )
            {
                assertEquals( taxId, candidate.toString() );
            }
            assertDoesNotThrow( () -> new TaxIDGerman( candidate.toString() ) );
            assertDoesNotThrow( () -> new TaxIDGerman( candidate.formatted() ) );
            assertDoesNotThrow( () -> new TaxIDGerman( "%s".formatted( candidate ) ) );
            assertEquals( "%s".formatted( candidate ), candidate.formatted() );
            assertDoesNotThrow( () -> new TaxIDGerman( "%#s".formatted( candidate ) ) );
            assertEquals( 20, "%20s".formatted( candidate ).length() );
            assertEquals( 20, "%#20s".formatted( candidate ).length() );
            assertEquals( 20, "%-#20s".formatted( candidate ).length() );
        }
        else
        {
            assertThrows( IllegalArgumentException.class, () -> new TaxIDGerman( taxId ) );
        }
    }   //  testConstructor()

    /**
     *  <p>{@summary Some tests for
     *  {@link TaxIDGerman#isValid(CharSequence)}.}</p>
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
     *  <p>{@summary Some tests for
     *  {@link TaxIDGerman#isValid(CharSequence)}.}</p>
     *
     *  @param  taxId   The tax id.
     *  @param  isValid {@true} if the id is valid, {@false} otherwise.
     *  @throws Exception   Something went wrong unexpectedly.
     */
    @ParameterizedTest
    @MethodSource( "provideTaxIDArguments")
    final void testIsValid( final String taxId, final boolean isValid ) throws Exception
    {
        skipThreadTest();

        assertEquals( isValid, isValid( taxId ) );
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

        assertTrue( StringConverter.forClass( TaxIDGerman.class ).isPresent() );
    }   //  testRetrieveStringConverter()
}
//  class TestTaxID

/*
 *  End of File
 */