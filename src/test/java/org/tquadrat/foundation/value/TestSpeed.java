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
import static java.lang.System.out;
import static java.util.Arrays.asList;
import static org.apiguardian.api.API.Status.STABLE;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Length.Unit.METER;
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
import org.tquadrat.foundation.value.Speed.Unit;

/**
 *  <p>{@summary Tests for the classes
 *  {@link Unit},
 *  and
 *  {@link Speed}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestSpeed.java 1354 2026-12-20 16:10:30Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestSpeed.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestSpeed" )
public class TestSpeed extends DimensionedValueTestBase<Unit,Speed>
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
    public TestSpeed() { super( Speed.class ); }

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
    protected final DimensionedValueStringConverter<Unit,Speed> getStringConverter()
    {
        return SpeedStringConverter.INSTANCE;
    }   //  getStringConverter()

    /**
     *  {@inheritDoc}
     */
    @Override
    @Test
    final void testValueTypeConstructor() throws Exception
    {
        skipThreadTest();

        final var length = new Length( METER, BigDecimal.ONE );
        final var time = new Time( SECOND, BigDecimal.ONE );

        assertThrows( NullArgumentException.class, () -> new Speed( null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Speed( null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Speed( null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Speed( Unit.KNOT, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Speed( Unit.KNOT, (String) null ) );

        assertThrows( NullArgumentException.class, () -> new Speed( Unit.KNOT, length, null ) );
        assertThrows( NullArgumentException.class, () -> new Speed( Unit.KNOT, null, time ) );

        assertThrows( NullArgumentException.class, () -> new Speed( null ) );

        assertThrows( EmptyArgumentException.class, () -> new Speed( Unit.KNOT, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new Speed( Unit.KNOT, " " ) );

        assertThrows( IllegalArgumentException.class, () -> new Speed( Unit.KNOT, BigDecimal.ONE.negate() ) );
        assertThrows( IllegalArgumentException.class, () -> new Speed( Unit.KNOT, -1.0 ) );
        assertThrows( IllegalArgumentException.class, () -> new Speed( Unit.KNOT, "-1.0" ) );
    }   //  testValueTypeConstructor()

    /**
     *  Provides test values for
     *  {@link DimensionedValueTestBase#testValueConversion(org.tquadrat.foundation.lang.value.DimensionedValue)}.
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<Speed> valueProvider() throws Exception
    {
        final Builder<Speed> builder = Stream.builder();
        for( final var u : Unit.values() )
        {
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new Speed( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new Speed( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1e10 ) )
            {
                builder.add( new Speed( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProvider()
}
//  class TestSpeed

/*
 *  End of File
 */