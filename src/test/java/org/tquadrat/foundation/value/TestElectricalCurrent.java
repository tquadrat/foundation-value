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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.value.ElectricalCurrent.Unit.AMPERE;
import static org.tquadrat.foundation.value.ElectricalCurrent.Unit.KILOAMPERE;
import static org.tquadrat.foundation.value.ElectricalCurrent.Unit.MILLIAMPERE;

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
import org.tquadrat.foundation.lang.StringConverter;

/**
 *  <p>{@summary Tests for the classes
 *  {@link ElectricalCurrent.Unit},
 *  {@link ElectricalCurrent},
 *  and
 *  {@link ElectricalCurrentStringConverter}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestElectricalCurrent.java 1358 2026-12-24 16:44:14Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestElectricalCurrent.java 1358 2026-12-24 16:44:14Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestElectricalCurrent" )
public class TestElectricalCurrent extends DimensionedValueTestBase<ElectricalCurrent.Unit,ElectricalCurrent>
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
    public TestElectricalCurrent() { super( ElectricalCurrent.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final Collection<ElectricalCurrent.Unit> getDimensions()
    {
        return asList( ElectricalCurrent.Unit.values() );
    }   //  getDimensions()

    /**
     *  {@inheritDoc}
     */
    @Override
    protected final StringConverter<ElectricalCurrent> getStringConverter()
    {
        final var converter = StringConverter.forClass( ElectricalCurrent.class );
        assertTrue( converter.isPresent() );
        final var retValue = converter.get();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  getStringConverter()

    /**
     *  Some tests for the formatting.
     *
     *  @throws Exception   Something went awfully wrong.
     */
    @Test
    final void testFormatting() throws Exception
    {
        skipThreadTest();

        var candidate = new ElectricalCurrent( KILOAMPERE, "22.4456789" );

        assertEquals( "22,445679 kA", format( GERMANY, "%#s", candidate ) );

        candidate = new ElectricalCurrent( MILLIAMPERE, "10" );
        assertEquals( "10,000000 mA", format( GERMANY, "%#s", candidate ) );

        assertEquals( "10,00 mA", format( GERMANY, "%6.2s", candidate ) );
    }   //  testFormatting()

    /**
     *  {@inheritDoc}
     */
    @Override
    @Test
    final void testValueTypeConstructor() throws Exception
    {
        skipThreadTest();

        assertThrows( NullArgumentException.class, () -> new ElectricalCurrent( null, BigDecimal.ONE ) );
        assertThrows( NullArgumentException.class, () -> new ElectricalCurrent( null, 1.0 ) );
        assertThrows( NullArgumentException.class, () -> new ElectricalCurrent( null, "1.0" ) );

        assertThrows( NullArgumentException.class, () -> new ElectricalCurrent( AMPERE, (BigDecimal) null ) );
        assertThrows( NullArgumentException.class, () -> new ElectricalCurrent( AMPERE, (String) null ) );

        assertThrows( EmptyArgumentException.class, () -> new ElectricalCurrent( AMPERE, EMPTY_STRING ) );

        assertThrows( BlankArgumentException.class, () -> new ElectricalCurrent( AMPERE, " " ) );
    }   //  testValueTypeConstructor()

    /**
     *  Provides test values for
     *  {@link #testValueConversion(ElectricalCurrent)}.
     *
     *  @return The test values.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    static final Stream<ElectricalCurrent> valueProvider() throws Exception
    {
        final Builder<ElectricalCurrent> builder = Stream.builder();
        for( final var u : ElectricalCurrent.Unit.values() )
        {
            for( final var v : List.of( "0.0", "1", "3.1415", "23456789", "1024" ) )
            {
                builder.add( new ElectricalCurrent( u, v ) );
            }
            for( final var v : List.of( BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.TEN ) )
            {
                builder.add( new ElectricalCurrent( u, v ) );
            }
            for( final var v : List.of( 0.0, 0.1, 0.2, 0.25, 0.5, 1, 2, 3.1415, 1e10 ) )
            {
                builder.add( new ElectricalCurrent( u, v ) );
            }
        }
        builder.add( null );

        final var retValue = builder.build();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  valueProviderBigDecimal()
}
//  class TestElectricalCurrent

/*
 *  End of File
 */