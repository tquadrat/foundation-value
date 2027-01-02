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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.Force.Unit.NEWTON;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

import org.apiguardian.api.API;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.EmptyArgumentException;
import org.tquadrat.foundation.exception.NullArgumentException;
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.value.Force.Unit;

/**
 *  <p>{@summary Tests for the classes
 *  {@link Force.Unit},
 *  {@link Force},
 *  and
 *  {@link ForceStringConverter}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestForce.java 1354 2026-12-20 16:10:30Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestForce.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestForce" )
public class TestForce extends DimensionedValueTestBase<Unit,Force>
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
    public TestForce() { super( Force.class ); }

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
    protected final StringConverter<Force> getStringConverter()
    {
        final var converter = StringConverter.forClass( Force.class );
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

        assertThrows( NullArgumentException.class, () -> new Force( null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new Force( null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new Force( null, "1.0" ) );
        assertThrows( NullArgumentException.class, () -> new Force( NEWTON, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new Force( NEWTON, (String) null ) );

        assertThrows( EmptyArgumentException.class, () -> new Force( NEWTON, EMPTY_STRING ) );
    }   //  testValueTypeConstructor()

    /**
     *  <p>{@summary Provides test values for
     *  {@link #testValueConversion(Force)}.}</p>
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<Force> valueProvider() throws Exception
    {
        final Builder<Force> builder = Stream.builder();
        for( final var u : Unit.values() )
        {
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new Force( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new Force( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1.0E+10 ) )
            {
                builder.add( new Force( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProviderBigDecimal()
}
//  class TestForce

/*
 *  End of File
 */