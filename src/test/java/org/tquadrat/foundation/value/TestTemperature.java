/*
 * ============================================================================
 * Copyright © 2002-2020 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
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

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Temperature.Unit.KELVIN;
import static org.tquadrat.foundation.value.Temperature.Unit.RANKINE;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.value.Temperature.Unit;

/**
 *  Tests for the classes
 *  {@link Unit},
 *  {@link Temperature},
 *  and
 *  {@link TemperatureStringConverter}.
 *
 *  @extauthor Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestTemperature.java 1355 2026-12-21 23:51:14Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestTemperature.java 1355 2026-12-21 23:51:14Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestTemperature" )
public class TestTemperature extends DimensionedValueTestBase<Unit,Temperature>
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final Collection<Unit> getDimensions()
    {
        return asList( Unit.values() );
    }   //  getDimensions()

    /**
     *  {@inheritDoc}
     */
    @Override
    protected final StringConverter<Temperature> getStringConverter()
    {
        final var converter = StringConverter.forClass( Temperature.class );
        assertTrue( converter.isPresent() );
        final var retValue = converter.get();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  getStringConverter()

    /**
     *  {@inheritDoc}
     */
    @Override
    @Test
    final void testValueTypeConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new Temperature( null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Temperature( null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Temperature( null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Temperature( Unit.RØMER, (String) null ) );

        assertThrows( EmptyArgumentException.class, () -> new Temperature( Unit.RØMER, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new Temperature( Unit.RØMER, " " ) );
    }   //  testValueTypeConstructor()

    /**
     *  Tests the validation.
     *
     *  @param  dimension   The units.
     *  @throws Exception   Something unexpected went wrong.
     */
    @ParameterizedTest
    @EnumSource( Unit.class )
    final void testValidation( final Unit dimension ) throws Exception
    {
        final var value = new BigDecimal( "-1234.5678" );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( dimension, value ) );
    }   //  testValidation()

    /**
     *  Provides test values for
     *  {@link #testValueConversion(Temperature)}.
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<Temperature> valueProvider() throws Exception
    {
        final Builder<Temperature> builder = Stream.builder();
        for( final var u : Unit.values() )
        {
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new Temperature( u, v ) );
            }
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new Temperature( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1.0E+10 ) )
            {
                builder.add( new Temperature( u, v ) );
            }
            if( EnumSet.of( KELVIN, RANKINE ).contains( u ) ) continue;
            for( final var v : List.of( "-1", "-3.1415", "-10.24" ) )
            {
                builder.add( new Temperature( u, v ) );
            }
            for( final var v : List.of( -0.1, -0.2, -0.25, -0.5, -1, -2, -3.1415 ) )
            {
                builder.add( new Temperature( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProvider()
}
//  class TestTemperature

/*
 *  End of File
 */