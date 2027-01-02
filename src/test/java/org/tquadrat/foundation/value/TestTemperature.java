/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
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
import static org.apiguardian.api.API.Status.STABLE;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Temperature.Unit.CELSIUS;
import static org.tquadrat.foundation.value.Temperature.Unit.DELISLE;
import static org.tquadrat.foundation.value.Temperature.Unit.FAHRENHEIT;
import static org.tquadrat.foundation.value.Temperature.Unit.KELVIN;
import static org.tquadrat.foundation.value.Temperature.Unit.NEWTON;
import static org.tquadrat.foundation.value.Temperature.Unit.RANKINE;
import static org.tquadrat.foundation.value.Temperature.Unit.REAUMUR;
import static org.tquadrat.foundation.value.Temperature.Unit.RØMER;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

import org.apiguardian.api.API;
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
 *  <p>{@summary Tests for the classes
 *  {@link Unit},
 *  {@link Temperature},
 *  and
 *  {@link TemperatureStringConverter}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestTemperature.java 1361 2026-12-26 17:01:22Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestTemperature.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestTemperature" )
public class TestTemperature extends DimensionedValueTestBase<Unit,Temperature>
{
        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @since 0.25.18
     */
    @API( status = STABLE, since = "0.25.18" )
    public TestTemperature() { super( Temperature.class ); }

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
        assertThrows( NullArgumentException.class, () -> new Temperature( RØMER, (String) null ) );

        assertThrows( EmptyArgumentException.class, () -> new Temperature( RØMER, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new Temperature( RØMER, " " ) );

        assertThrows( IllegalArgumentException.class, () -> new Temperature( KELVIN, -0.10 ) );
        assertDoesNotThrow( () -> new Temperature( KELVIN, 0.0 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( CELSIUS, -273.25 ) );
        assertDoesNotThrow( () -> new Temperature( CELSIUS, -273.15 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( FAHRENHEIT, -459.77 ) );
        assertDoesNotThrow( () -> new Temperature( FAHRENHEIT, -459.67 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( RANKINE, -0.10 ) );
        assertDoesNotThrow( () -> new Temperature( RANKINE, 0.0 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( DELISLE, 559.735 ) );
        assertDoesNotThrow( () -> new Temperature( DELISLE, 559.725 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( REAUMUR, -218.62 ) );
        assertDoesNotThrow( () -> new Temperature( REAUMUR, -218.52 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( NEWTON, -90.1495 ) );
        assertDoesNotThrow( () -> new Temperature( NEWTON, -90.1395 ) );
        assertThrows( IllegalArgumentException.class, () -> new Temperature( RØMER, -135.91375 ) );
        assertDoesNotThrow( () -> new Temperature( RØMER, -135.90375 ) );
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
        for( final var value : List.of( new BigDecimal( "-1234.5678" ), new BigDecimal( "1234.5678" ) ) )
        {
            if( !dimension.validateAbsoluteZero( value ) )
            {
                assertThrows( IllegalArgumentException.class, () -> new Temperature( dimension, value ) );
            }
        }
    }   //  testValidation()

    /**
     *  <p>{@summary Provides test values for
     *  {@link #testValueConversion(Temperature)}.}</p>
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
            for( final var v : List.of( "0.0", "1", "3.1415", "373.15", "559.725", "23456789", "1024" ) )
            {
                if( (u == DELISLE) && (new BigDecimal( v ).doubleValue() > 559.725) ) continue;
                builder.add( new Temperature( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 373.15, 559.725, 1.0E+10 ) )
            {
                if( (u == DELISLE) && (v.doubleValue() > 559.725) ) continue;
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