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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Acceleration.STANDARD_G;
import static org.tquadrat.foundation.lang.value.DimensionedValue.ROUNDING_MATH_CONTEXT;
import static org.tquadrat.foundation.value.Acceleration.Unit.METER_PER_SQUARE_SECOND;
import static org.tquadrat.foundation.value.Length.Unit.METER;
import static org.tquadrat.foundation.value.Speed.Unit.KILOMETER_PER_HOUR;
import static org.tquadrat.foundation.value.Speed.ZERO_SPEED;
import static org.tquadrat.foundation.value.Time.Unit.SECOND;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

import org.apiguardian.api.API;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.BlankArgumentException;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.util.stringconverter.DimensionedValueStringConverter;
import org.tquadrat.foundation.value.Acceleration.Unit;

/**
 *  <p>{@summary Tests for the classes
 *  {@link Unit},
 *  and
 *  {@link Acceleration}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestSpeed.java 1354 2026-12-20 16:10:30Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestSpeed.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestVelocity" )
public class TestAcceleration extends DimensionedValueTestBase<Unit,Acceleration>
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
    public TestAcceleration() { super( Acceleration.class ); }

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
    protected final DimensionedValueStringConverter<Unit,Acceleration> getStringConverter()
    {
        return AccelerationStringConverter.INSTANCE;
    }   //  getStringConverter()

    /**
     *  <p>{@summary Some tests for
     *  {@link Acceleration#calcAcceleration(Unit,Speed,Speed,Time)}.}</p>
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testCalcAcceleration() throws Exception
    {
        skipThreadTest();

        final var dimension = METER_PER_SQUARE_SECOND;
        final var startSpeed = ZERO_SPEED;
        final var terminalSpeed = new Speed( KILOMETER_PER_HOUR, BigDecimal.valueOf( 100 ) );
        final var time = new Time( SECOND, BigDecimal.valueOf( 10 ) );
        final var zeroTime = new Time( SECOND, BigDecimal.ZERO );

        assertThrows( NullArgumentException.class, () -> Acceleration.calcAcceleration( null, startSpeed, terminalSpeed, time ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAcceleration( dimension, null, terminalSpeed, time ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAcceleration( dimension, startSpeed, null, time ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAcceleration( dimension, startSpeed, terminalSpeed, null ) );
        assertThrows( IllegalArgumentException.class, () -> Acceleration.calcAcceleration( dimension, startSpeed, terminalSpeed, zeroTime ) );
        final var result = assertDoesNotThrow( () -> Acceleration.calcAcceleration( dimension, startSpeed, terminalSpeed, time ) );
        assertNotNull( result );
        assertEquals( 2.7777777777777777, result.value().round( ROUNDING_MATH_CONTEXT ).doubleValue() );
    }   //  testCalcAcceleration()

    /**
     *  <p>{@summary Some tests for
     *  {@link Acceleration#calcAccelerationTime(Time.Unit,Speed,Speed,Acceleration)}.}</p>
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testCalcAccelerationTime() throws Exception
    {
        skipThreadTest();

        final var dimension = SECOND;
        final var startSpeed = ZERO_SPEED;
        final var terminalSpeed = new Speed( KILOMETER_PER_HOUR, BigDecimal.valueOf( 100 ) );
        final var time = new Time( SECOND, BigDecimal.valueOf( 10 ) );
        final var acceleration = Acceleration.calcAcceleration( METER_PER_SQUARE_SECOND, startSpeed, terminalSpeed, time );
        final var zeroAcceleration = new Acceleration( METER_PER_SQUARE_SECOND, BigDecimal.ZERO );

        assertThrows( NullArgumentException.class, () -> Acceleration.calcAccelerationTime( null, startSpeed, terminalSpeed, acceleration ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAccelerationTime( dimension, null, terminalSpeed, acceleration ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAccelerationTime( dimension, startSpeed, null, acceleration ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcAccelerationTime( dimension, startSpeed, terminalSpeed, null ) );
        assertThrows( IllegalArgumentException.class, () -> Acceleration.calcAccelerationTime( dimension, startSpeed, terminalSpeed, zeroAcceleration ) );
        final var result = assertDoesNotThrow( () -> Acceleration.calcAccelerationTime( dimension, startSpeed, terminalSpeed, acceleration ) );
        assertNotNull( result );
        assertEquals( time, result );
    }   //  testCalcAccelerationTime()

    /**
     *  <p>{@summary Some tests for
     *  {@link Acceleration#calcBrakingDistance(Length.Unit,Speed,Acceleration)}.}</p>
     *
     *  @throws Exception   Some unexpected went wrong.
     */
    @Test
    final void testCalcBrakingDistance() throws Exception
    {
        skipThreadTest();

        final var dimension = METER;
        final var startSpeed = new Speed( KILOMETER_PER_HOUR, BigDecimal.valueOf( 100 ) );
        final var acceleration = STANDARD_G;
        final var zeroAcceleration = new Acceleration( METER_PER_SQUARE_SECOND, BigDecimal.ZERO );

        assertThrows( NullArgumentException.class, () -> Acceleration.calcBrakingDistance( null, startSpeed, acceleration ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcBrakingDistance( dimension, null, acceleration ) );
        assertThrows( NullArgumentException.class, () -> Acceleration.calcBrakingDistance( dimension, startSpeed, null ) );
        assertThrows( IllegalArgumentException.class, () -> Acceleration.calcBrakingDistance( dimension, startSpeed, zeroAcceleration ) );
        final var result = assertDoesNotThrow( () -> Acceleration.calcBrakingDistance( dimension, startSpeed, acceleration ) );
        assertNotNull( result );
        assertEquals( 39.340903278469455, result.value().round( ROUNDING_MATH_CONTEXT ).doubleValue() );
    }   //  testCalcBrakingDistance()

    /**
     *  {@inheritDoc}
     */
    @Override
    @Test
    final void testValueTypeConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new Acceleration( null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Acceleration( null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Acceleration( null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Acceleration( Unit.KNOT_PER_SECOND, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Acceleration( Unit.KNOT_PER_SECOND, (String) null ) );

        assertThrows( EmptyArgumentException.class, () -> new Acceleration( Unit.KNOT_PER_SECOND, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new Acceleration( Unit.KNOT_PER_SECOND, " " ) );

        assertDoesNotThrow( () -> new Acceleration( Unit.KNOT_PER_SECOND, BigDecimal.ONE.negate() ) );
        assertDoesNotThrow( () -> new Acceleration( Unit.KNOT_PER_SECOND, -1.0 ) );
        assertDoesNotThrow( () -> new Acceleration( Unit.KNOT_PER_SECOND, "-1.0" ) );
    }   //  testValueTypeConstructor()

    /**
     *  Provides test values for
     *  {@link DimensionedValueTestBase#testValueConversion(org.tquadrat.foundation.lang.value.DimensionedValue)}.
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<Acceleration> valueProvider() throws Exception
    {
        final Builder<Acceleration> builder = Stream.builder();
        for( final var u : Unit.values() )
        {
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1e10 ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
            for( final var v : List.of( "-1", "-3.1415", "-23456789", "-1024" ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ONE.negate(), BigDecimal.TEN.negate() ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
            for( final var v : List.of( -0.1, -0.2, -0.25, -0.5, -1, -2, -3.1415, -1e10 ) )
            {
                builder.add( new Acceleration( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProvider()
}
//  class TestVelocity

/*
 *  End of File
 */