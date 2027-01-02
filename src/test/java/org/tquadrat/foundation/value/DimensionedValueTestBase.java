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

import static java.lang.Integer.max;
import static java.lang.Integer.min;
import static java.lang.String.format;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.STABLE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.value.DimensionedValue.ROUNDING_MODE;
import static org.tquadrat.foundation.lang.value.DimensionedValue.VALUE_SCALE;
import static org.tquadrat.foundation.value.Temperature.Unit.DELISLE;
import static org.tquadrat.foundation.value.Temperature.Unit.KELVIN;
import static org.tquadrat.foundation.value.Temperature.Unit.RANKINE;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;

import org.apiguardian.api.API;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.lang.value.Dimension;
import org.tquadrat.foundation.lang.value.DimensionWithLinearConversion;
import org.tquadrat.foundation.lang.value.DimensionedValue;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary The abstract base class for tests of classes that are derived from
 *  {@link DimensionedValue}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: DimensionedValueTestBase.java 1361 2026-12-26 17:01:22Z tquadrat $
 *
 *  @param  <D> The type for the dimension.
 *  @param  <T> The type for the dimensioned value.
 */
@ClassVersion( sourceVersion = "$Id: DimensionedValueTestBase.java 1361 2026-12-26 17:01:22Z tquadrat $" )
public abstract class DimensionedValueTestBase<D extends Dimension, T extends DimensionedValue<D>> extends TestBaseClass
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The class under test.}</p>
     *
     *  @since 0.25.18
     */
    @API( status = INTERNAL, since = "0.25.18" )
    private final Class<T> m_ClassUnderTest;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  classUnderTest  The class under test.
     *
     *  @since 0.25.18
     */
    @API( status = STABLE, since = "0.25.18" )
    protected DimensionedValueTestBase( final Class<T> classUnderTest )
    {
        m_ClassUnderTest = requireNonNullArgument( classUnderTest, "classUnderTest" );
    }   //  DimensionedValueTestBase()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Determines the class for the dimension.}</p>
     *
     *  @return The enum class.
     */
    @SuppressWarnings( "unchecked" )
    protected Class<D> determineEnumClass()
    {
        Class<D> retValue = null;
        final var dimensions = new ArrayList<>( getDimensions() );
        if( dimensions.getFirst() instanceof final Enum<?> enumConstant )
        {
            retValue = (Class<D>) enumConstant.getDeclaringClass();
        }
        else
        {
            fail( "Dimension is not an enum" );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  determineEnumClass()

    /**
     *  <p>{@summary Returns the dimensions for the class under test.}</p>
     *
     *  @return The dimensions.
     */
    protected abstract Collection<D> getDimensions();

    /**
     *  <p>{@summary Returns the instance of
     *  {@link org.tquadrat.foundation.lang.StringConverter}
     *  for the class under test.}</p>
     *
     *  @return The string converter.
     */
    protected abstract StringConverter<T> getStringConverter();

    /**
     *  <p>{@summary Tests the methods
     *  {@link DimensionedValue#clone()}.}</p>
     *
     *  @param  value   The value for the tests.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( {"JUnit5MalformedParameterized", "unused"} )
    @ParameterizedTest
    @MethodSource( "valueProvider" )
    final void testCopyAndClone( final T value ) throws Exception
    {
        skipThreadTest();

        assumeFalse( isNull( value ) );

        @SuppressWarnings( "unchecked" )
        final var clone = (T) value.clone();
        assertNotNull( clone );
        assertEquals( clone, value );
        assertNotSame( clone, value );

        @SuppressWarnings( "unchecked" )
        final var copy = (T) value.copy();
        assertNotNull( copy );
        assertEquals( copy, value );
        assertNotSame( copy, value );

        for( final var dimension : getDimensions() )
        {
            final var otherCopy = value.copy( dimension );
            assertNotNull( otherCopy );
            assertEquals( otherCopy, value );
            assertNotSame( otherCopy, value );
        }
    }   //  testCopyAndClone()

    /**
     *  <p>{@summary Tests the methods
     *  {@link Dimension#fromBase()}
     *  and
     *  {@link Dimension#toBase()}.}</p>
     *  <p>More precisely, it tests the instances of
     *  {@link java.util.function.UnaryOperator}
     *  that are returned by these methods.</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @Test
    final void testFromToBase() throws Exception
    {
        skipThreadTest();

        for( final var candidate : getDimensions() )
        {
            for( final var value : List.of( BigDecimal.ZERO.setScale( VALUE_SCALE, ROUNDING_MODE ), BigDecimal.ONE.setScale( VALUE_SCALE, ROUNDING_MODE ), new BigDecimal( StrictMath.PI ).setScale( VALUE_SCALE, ROUNDING_MODE ) ) )
            {
                final UnaryOperator<BigDecimal> toBase = candidate.toBase();
                final UnaryOperator<BigDecimal> fromBase = candidate.fromBase();

                @SuppressWarnings( "UnnecessaryLocalVariable" )
                final var expected = value;
                final var expectedScale = expected.scale();

                final var fromToBase = fromBase.apply( toBase.apply( value ) );
                final var fromToBaseScale = fromToBase.scale();
                var scale = max( min( expectedScale, fromToBaseScale ), 1 );
                assertEquals( expected.setScale( scale, ROUNDING_MODE ).round( new MathContext( scale - 1, ROUNDING_MODE ) ).doubleValue(), fromToBase.setScale( scale, ROUNDING_MODE ).round( new MathContext( scale - 1, ROUNDING_MODE ) ).doubleValue() );

                final var toFromBase = toBase.apply( fromBase.apply( value ) );
                final var toFromBaseScale = toFromBase.scale();
                scale = max( min( expectedScale, toFromBaseScale ), 1 );
                assertEquals( expected.setScale( scale, ROUNDING_MODE ).round( new MathContext( scale - 1, ROUNDING_MODE ) ).doubleValue(), toFromBase.setScale( scale, ROUNDING_MODE ).round( new MathContext( scale - 1, ROUNDING_MODE ) ).doubleValue() );
            }
        }
    }   //  testFromToBase()

    /**
     *  <p>{@summary Tests the method
     *  {@link DimensionedValue#newInstance(Dimension, BigDecimal)}.}</p>
     *
     *  @param  value   The value for the tests.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( {"JUnit5MalformedParameterized", "unused"} )
    @ParameterizedTest
    @MethodSource( "valueProvider" )
    final void testNewInstance( final T value ) throws Exception
    {
        skipThreadTest();

        assumeFalse( isNull( value ) );

        for( final var dimension : getDimensions() )
        {
            //---* Same dimension *--------------------------------------------
            if( dimension == value.getUnit() ) continue;

            if( dimension instanceof final DimensionWithLinearConversion dimensionWithFactor )
            {
                //---* Alternative unit *--------------------------------------
                if( dimensionWithFactor.factor().compareTo( ((DimensionWithLinearConversion) value.getUnit()).factor() ) == 0 ) continue;
            }

            //---* Base value is zero *----------------------------------------
            if( value.baseValue().compareTo( BigDecimal.ZERO ) == 0 ) continue;
            final var number = value.value();

            //---* Effective value is zero *-----------------------------------
            if( number.compareTo( BigDecimal.ZERO ) == 0 ) continue;

            if( dimension instanceof final Temperature.Unit unit )
            {
                if( Set.of( KELVIN, RANKINE ).contains( dimension ) )
                {
                    if( value.value().signum() < 0 ) continue;
                }
                if( (unit == DELISLE) && !unit.validateAbsoluteZero( value.value() ) ) continue;
            }
            final var other = value.newInstance( dimension, value.value() );
            assertNotEquals( other, value );
        }
    }   //  testNewInstance()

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

        assertTrue( StringConverter.forClass( m_ClassUnderTest ).isPresent() );
    }   //  testRetrieveStringConverter()

    /**
     *  <p>{@summary Tests for the instance of
     *  {@link org.tquadrat.foundation.lang.StringConverter}
     *  for the class under test.}</p>
     *
     *  @param  value   The value for the tests.
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( {"JUnit5MalformedParameterized", "unused"} )
    @ParameterizedTest
    @MethodSource( "valueProvider" )
    final void testStringConverter( final T value ) throws Exception
    {
        skipThreadTest();

        final var candidate = getStringConverter();
        assertNotNull( candidate );

        final var valueAsString = candidate.toString( value );
        if( isNull( value ) )
        {
            assertNull( valueAsString );
        }
        else
        {
            assertNotNull( valueAsString );
        }
        final var valueFromString = candidate.fromString( valueAsString );
        if( isNull( value ) )
        {
            assertNull( valueFromString );
        }
        else
        {
            assertNotNull( valueFromString );
        }
        assertEquals( value, valueFromString );
    }   //  testStringConverter()

    /**
     *  <p>{@summary Tests for the instance of
     *  {@link org.tquadrat.foundation.lang.StringConverter}
     *  for the class under test.}</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    @Test
    final void testStringConverterWithNullArgument() throws Exception
    {
        skipThreadTest();

        final var candidate = getStringConverter();
        assertNotNull( candidate );

        assertNull( candidate.fromString( null ) );
        assertNull( candidate.toString( null ) );
    }   //  testStringConverterWithNullArgument()

    /**
     *  <p>{@summary Tests whether the unit symbols for the dimensions are
     *  unique.}</p>
     */
    @Test
    final void testUniqueness()
    {
        skipThreadTest();

        final var dimensions = getDimensions();

        final var unitCount = dimensions.stream()
            .map( Dimension::unitSymbol )
            .distinct()
            .count();

        assertEquals( dimensions.size(), unitCount, format( "Duplicate unit symbol for %s", determineEnumClass().getName() ) );
    }   //  testUniqueness()

    /**
     *  <p>{@summary Tests for the instance of
     *  {@link org.tquadrat.foundation.lang.StringConverter}
     *  for the class under test.}</p>
     *
     *  @param  value   The value for the tests.
     *  @throws Exception   Something unexpected went wrong.
     */
    /*
     * The 'value provider' method will be provided by the implementing class.
     */
    @SuppressWarnings( "JUnit5MalformedParameterized" )
    @ParameterizedTest
    @MethodSource( "valueProvider" )
    final void testValueConversion( final T value ) throws Exception
    {
        skipThreadTest();

        final var candidate = getStringConverter();
        assertNotNull( candidate );

        assertEquals( value, candidate.fromString( candidate.toString( value ) ) );
    }   //  testValueConversion()

    /**
     *  <p>{@summary Tests the constructors for the value type.}</p>
     *
     *  @throws Exception   Something unexpected went wrong.
     */
    @SuppressWarnings( "unused" )
    @Test
    abstract void testValueTypeConstructor() throws Exception;
}
//  class DimensionedValueTestBase

/*
 *  End of File
 */