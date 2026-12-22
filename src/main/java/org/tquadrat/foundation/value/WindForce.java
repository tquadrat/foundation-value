/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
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

import static java.lang.Double.max;
import static java.lang.String.format;
import static java.math.MathContext.DECIMAL128;
import static java.util.Arrays.stream;
import static java.util.Comparator.naturalOrder;
import static java.util.stream.Collectors.joining;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.i18n.I18nUtil.retrieveText;
import static org.tquadrat.foundation.lang.CommonConstants.CR;
import static org.tquadrat.foundation.lang.DebugOutput.ifDebug;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.value.Speed.Unit.KNOT;
import static org.tquadrat.foundation.value.Speed.Unit.METER_PER_SECOND;
import static org.tquadrat.foundation.value.internal.Tools.BASE_BUNDLE_NAME;
import static org.tquadrat.foundation.value.internal.Tools.retrieveName;

import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.IntStream;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.i18n.Text;
import org.tquadrat.foundation.i18n.Translation;
import org.tquadrat.foundation.lang.Lazy;
import org.tquadrat.foundation.util.RangeMap;
import org.tquadrat.foundation.value.Speed.Unit;

/**
 *  <p>{@summary The wind force according to the Beaufort table.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: WindForce.java 1354 2026-12-20 16:10:30Z tquadrat $
 *  @since 0.0.4
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: WindForce.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@API( status = STABLE, since = "0.0.4" )
public enum WindForce
{
        /*------------------*\
    ====** Enum Declaration **=================================================
        \*------------------*/
    /**
     *  <p>{@summary Wind force 0 Bft.}</p>
     */
    @Text
    (
        description = "The name for 0 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Windstille" ),
            @Translation( language = "en", text = "Calm" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT0( 0, "0.2" ),

    /**
     *  <p>{@summary Wind force 1 Bft.}</p>
     */
    @Text
    (
        description = "The name for 1 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Leiser Zug" ),
            @Translation( language = "en", text = "Light Air" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT1( 1, "1.5" ),

    /**
     *  <p>{@summary Wind force 2 Bft.}</p>
     */
    @Text
    (
        description = "The name for 2 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Leichte Brise" ),
            @Translation( language = "en", text = "Light Breeze" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT2( 2, "3.3" ),

    /**
     *  <p>{@summary Wind force 3 Bft.}</p>
     */
    @Text
    (
        description = "The name for 3 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Schwache Brise" ),
            @Translation( language = "en", text = "Gentle Breeze" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT3( 3, "5.4" ),

    /**
     *  <p>{@summary Wind force 4 Bft.}</p>
     */
    @Text
    (
        description = "The name for 4 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Mäßige Brise" ),
            @Translation( language = "en", text = "Moderate Breeze" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT4( 4, "8.9" ),

    /**
     *  <p>{@summary Wind force 5.}</p>
     */
    @Text
    (
        description = "The name for 5 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Frische Brise" ),
            @Translation( language = "en", text = "Fresh Breeze" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT5( 5, "11.0" ),

    /**
     *  <p>{@summary Wind force 6.}</p>
     */
    @Text
    (
        description = "The name for 6 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Starker Wind" ),
            @Translation( language = "en", text = "Strong Breeze" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT6( 6, "14.0" ),

    /**
     *  <p>{@summary Wind force 7.}</p>
     */
    @Text
    (
        description = "The name for 7 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Steifer Wind" ),
            @Translation( language = "en", text = "Moderate Gale" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT7( 7, "17.0" ),

    /**
     *  <p>{@summary Wind force 8.}</p>
     */
    @Text
    (
        description = "The name for 8 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Stürmischer Wind" ),
            @Translation( language = "en", text = "Gale" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT8( 8, "21.0" ),

    /**
     *  <p>{@summary Wind force 9.}</p>
     */
    @Text
    (
        description = "The name for 9 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Sturm" ),
            @Translation( language = "en", text = "Strong Gale" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT9( 9, "24.0" ),

    /**
     *  <p>{@summary Wind force 10 Bft.}</p>
     */
    @Text
    (
        description = "The name for 10 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Schwerer Sturm" ),
            @Translation( language = "en_GB", text = "Whole Gale" ),
            @Translation( language = "en", text = "Storm" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT10( 10, "28.0" ),

    /**
     *  <p>{@summary Wind force 11 Bft.}</p>
     */
    @Text
    (
        description = "The name for 11 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Orkanartiger Sturm" ),
            @Translation( language = "en_GB", text = "Storm" ),
            @Translation( language = "en", text = "Violent Storm" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT11( 11, "33.0" ),

    /**
     *  <p>{@summary Wind force 12 Bft.}</p>
     */
    @Text
    (
        description = "The name for 12 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Orkan" ),
            @Translation( language = "en", text = "Hurricane" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT12( 12, "36.9" ),

    /**
     *  <p>{@summary Wind force 13 Bft.}; although it is not official, we added
     *  it to the list.</p>
     */
    @Text
    (
        description = "The name for 13 Bft.",
        translations =
        {
            @Translation( language = "de", text = "Schwerer Orkan" ),
            @Translation( language = "en", text = "Heavy Hurricane" )
        }
    )
    @SuppressWarnings( "FieldNamingConvention" )
    BFT13( 13, "113.2" );

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The speed factor.}</p>
     */
    private static final BigDecimal m_SpeedFactor = new BigDecimal( "0.836" );

        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The maximum wind speed in m/s.}</p>
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    private final Speed m_MaxSpeed;

    /**
     *  <p>{@summary The numerical value for the wind force.}</p>
     */
    private final int m_Number;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The translation table.}</p>
     */
    private static final Lazy<RangeMap<WindForce>> m_TranslationTable;

    static
    {
        @SuppressWarnings( "OverlyLongLambda" )
        final var supplier = (Supplier<RangeMap<WindForce>>) () ->
        {
            final var retValue = RangeMap.of( BFT13, true );
            double maxSpeed;
            for( final var windForce : values() )
            {
                if( windForce == BFT13 ) continue;
                maxSpeed = windForce.getMaxSpeed().baseValue().doubleValue();
                retValue.addRange( maxSpeed, windForce );
            }

            //---* Done *------------------------------------------------------
            return retValue;
        };
        m_TranslationTable = Lazy.use( supplier );
    }

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  number  The numerical wind force.
     *  @param  maxSpeed    The maximum wind speed for this wind force in m/s.
     */
    private WindForce( final int number, final String maxSpeed )
    {
        m_Number = number;
        m_MaxSpeed = new Speed( METER_PER_SECOND, maxSpeed );
    }   //  WindForce()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns the wind force for the given wind speed.}</p>
     *
     *  @param  speed   The wind speed in m/s.
     *  @return The wind force.
     */
    public static WindForce determineWindForce( final double speed )
    {
        return determineWindForce( METER_PER_SECOND, speed );
    }   //  determineWindForce()

    /**
     *  <p>{@summary Returns the wind force for the given wind speed.}</p>
     *
     *  @param  unit    The unit for the speed value.
     *  @param  speed   The wind speed.
     *  @return The wind force.
     */
    public static WindForce determineWindForce( final Unit unit, final double speed )
    {
        return determineWindForce( new Speed( requireNonNullArgument( unit, "unit" ), speed ) );
    }   //  determineWindForce()

    /**
     *  <p>{@summary Returns the wind force for the given wind speed.}</p>
     *
     *  @param  speed   The wind speed.
     *  @return The wind force.
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    public static WindForce determineWindForce( final Speed speed )
    {
        return m_TranslationTable.get().get( requireNonNullArgument( speed, "speed" ).baseValue().doubleValue() );
    }   //  determineWindForce()

    /**
     *  <p>{@summary Returns an empty
     *  {@link Set}
     *  of {@code WindForce} instances.}</p>
     *
     *  @return An empty set.
     */
    public static Set<WindForce> emptySet() { return EnumSet.noneOf( WindForce.class ); }

    /**
     *  <p>{@summary Returns maximum wind speed for this wind force.}</p>
     *
     *  @return The maximum speed.
     */
    public final Speed getMaxSpeed() { return m_MaxSpeed; }

    /**
     *  <p>{@summary Returns medium wind speed for this wind force.}</p>
     *
     *  @return The medium speed of wind for this wind force.
     */
    public final Speed getMediumSpeed()
    {
        final var number = BigDecimal.valueOf( max(  m_Number, 0.25 ) );
        final var value = m_SpeedFactor.multiply( number.multiply( number.sqrt( DECIMAL128 ), DECIMAL128 ) );
        final var retValue = new Speed( METER_PER_SECOND, value );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  getMediumSpeed()

    /**
     *  <p>{@summary Returns the wind force number.}</p>
     *
     *  @return The number.
     */
    public final int getNumber() { return m_Number; }

    /**
     *  <p>{@summary Prints a Beaufort table.}</p>
     *
     *  @return The table.
     */
    public static final String printTable()
    {
        //---* Get the names and the maximum wind speeds *---------------------
        final var names = new String [13];
        final var speeds = new Speed[13];
        for( final var v : values() )
        {
            if( v == BFT13 ) continue;
            final var index = v.getNumber();
            names [index] = v.toString();
            speeds [index] = v.getMaxSpeed().setUnit( KNOT );
        }
        @SuppressWarnings( "CallToNumericToString" )
        final var maxNameLen = stream( names ).map( String::length )
            .max( naturalOrder() )
            .orElse( Integer.valueOf( 32 ) )
            .toString();

        final var format = " % 3d: %-".concat( maxNameLen ).concat( "s %5.0s" );

        final var retValue = IntStream.range( 0, names.length )
            .mapToObj( index -> format( format, index, names [index], speeds [index] ) )
            .collect( joining( CR ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  printTable()
    /**
     *  {@inheritDoc}
     */
    @Override
    public final String toString()
    {
        final var retValue = retrieveName( this );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Returns the String representation for this wind force for
     *  the given language.}</p>
     *
     *  @param  locale  The locale.
     *  @return The String representation.
     */
    public final String toString( final Locale locale )
    {
        String retValue;
        try
        {
            final var module = getClass().getModule();
            final var bundle = ResourceBundle.getBundle( BASE_BUNDLE_NAME, requireNonNullArgument( locale, "locale" ), module );
            retValue = retrieveText( bundle, this );
        }
        catch( final MissingResourceException e )
        {
            ifDebug( e );
            retValue = toString();
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()
}
//  class WindForce

/*
 *  End of File
 */