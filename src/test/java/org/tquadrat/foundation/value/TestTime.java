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

import static java.lang.String.format;
import static java.util.Arrays.asList;
import static java.util.Locale.GERMANY;
import static org.apiguardian.api.API.Status.STABLE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Time.Unit.MILLISECOND;
import static org.tquadrat.foundation.value.Time.Unit.MINUTE;
import static org.tquadrat.foundation.value.Time.Unit.WEEK;
import static org.tquadrat.foundation.value.Time.Unit.YEAR;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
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

/**
 *  <p>{@summary Tests for the classes
 *  {@link Time.Unit}
 *  and
 *  {@link Time}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestTime.java 1355 2026-12-21 23:51:14Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestTime.java 1355 2026-12-21 23:51:14Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestTime" )
public class TestTime extends DimensionedValueTestBase<Time.Unit,Time>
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
    public TestTime() { super( Time.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final Collection<Time.Unit> getDimensions()
    {
        return asList( Time.Unit.values() );
    }   //  getDimensions()

    /**
     *  {@inheritDoc}
     */
    @Override
    protected final DimensionedValueStringConverter<Time.Unit,Time> getStringConverter()
    {
        return TimeStringConverter.INSTANCE;
    }   //  getStringConverter()

    /**
     *  <p>{@summary Some tests for the formatting.}</p>
     *
     *  @throws Exception   Something went awfully wrong.
     */
    @Test
    final void testFormatting() throws Exception
    {
        skipThreadTest();

        var candidate = new Time( YEAR, "22.4456789" );

        assertEquals( "22yr 23w 1d 18h 44min 15,738s", format( GERMANY, "%#s", candidate ) );

        candidate = new Time( MILLISECOND, "10" );
        assertEquals( "0,010s", format( GERMANY, "%#s", candidate ) );

        assertEquals( "10,00 ms", format( GERMANY, "%6.2s", candidate ) );
    }   //  testFormatting()

    /**
     *  <p>{@summary Test the values for Time.}</p>
     *
     *  @throws Exception   Something went awfully wrong.
     */
    @Test
    final void testTimeValues() throws Exception
    {
        skipThreadTest();

        var candidate = new Time( MILLISECOND, 10 );
        var value = candidate.baseValue();
        assertEquals( 0, new BigDecimal( "0.01" ).compareTo( value ) );

        candidate = new Time( MINUTE, 10 );
        value = candidate.baseValue();
        assertEquals( 0, new BigDecimal( "600" ).compareTo( value ) );
    }   //  testTimeValues()

    /**
     *  {@inheritDoc}
     */
    @Override
    @Test
    final void testValueTypeConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new Time( (Time.Unit) null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Time( (Time.Unit) null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Time( (Time.Unit) null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Time( (Time.Unit) null, Duration.ofDays( 1 ) ) );
        assertThrows( NullArgumentException.class, () -> new Time( (Time.Unit) null, Period.ofDays( 1 ) ) );

        assertThrows( NullArgumentException.class, () -> new Time( (TimeUnit) null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Time( (TimeUnit) null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Time( (TimeUnit) null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Time( (TimeUnit) null, Duration.ofDays( 1 ) ) );
        assertThrows( NullArgumentException.class, () -> new Time( (TimeUnit) null, Period.ofDays( 1 ) ) );

        assertThrows( NullArgumentException.class, () -> new Time( (ChronoUnit) null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Time( (ChronoUnit) null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Time( (ChronoUnit) null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Time( (ChronoUnit) null, Duration.ofDays( 1 ) ) );
        assertThrows( NullArgumentException.class, () -> new Time( (ChronoUnit) null, Period.ofDays( 1 ) ) );

        assertThrows( NullArgumentException.class, () -> new Time( WEEK, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( WEEK, (Number) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( WEEK, (String) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( WEEK, (Duration) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( WEEK, (Period) null ) );

        assertThrows( NullArgumentException.class, () -> new Time( TimeUnit.DAYS, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( TimeUnit.DAYS, (Number) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( TimeUnit.DAYS, (String) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( TimeUnit.DAYS, (Duration) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( TimeUnit.DAYS, (Period) null ) );

        assertThrows( NullArgumentException.class, () -> new Time( ChronoUnit.DAYS, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( ChronoUnit.DAYS, (Number) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( ChronoUnit.DAYS, (String) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( ChronoUnit.DAYS, (Duration) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( ChronoUnit.DAYS, (Period) null ) );

        assertThrows( EmptyArgumentException.class, () -> new Time( WEEK, EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> new Time( TimeUnit.DAYS, EMPTY_STRING ) );
        assertThrows( EmptyArgumentException.class, () -> new Time( ChronoUnit.DAYS, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new Time( WEEK, " " ) );
        assertThrows( BlankArgumentException.class, () -> new Time( TimeUnit.DAYS, " " ) );
        assertThrows( BlankArgumentException.class, () -> new Time( ChronoUnit.DAYS, " " ) );

        assertThrows( NullArgumentException.class, () -> new Time( (Duration) null ) );
        assertThrows( NullArgumentException.class, () -> new Time( (Period) null ) );
    }   //  testValueTypeConstructor()

    /**
     *  <p>{@summary Provides test values for
     *  {@link DimensionedValueTestBase#testValueConversion(org.tquadrat.foundation.lang.value.DimensionedValue)}.}</p>
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<Time> valueProvider() throws Exception
    {
        final Builder<Time> builder = Stream.builder();
        for( final var u : Time.Unit.values() )
        {
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new Time( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new Time( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1.0e10 ) )
            {
                builder.add( new Time( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProvider()
}
//  class TestTime

/*
 *  End of File
 */