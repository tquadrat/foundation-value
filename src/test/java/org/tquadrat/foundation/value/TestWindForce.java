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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.tquadrat.foundation.value.Speed.METER_PER_SECOND;
import static org.tquadrat.foundation.value.WindForce.BFT0;
import static org.tquadrat.foundation.value.WindForce.BFT1;
import static org.tquadrat.foundation.value.WindForce.BFT10;
import static org.tquadrat.foundation.value.WindForce.BFT11;
import static org.tquadrat.foundation.value.WindForce.BFT12;
import static org.tquadrat.foundation.value.WindForce.BFT13;
import static org.tquadrat.foundation.value.WindForce.BFT2;
import static org.tquadrat.foundation.value.WindForce.BFT3;
import static org.tquadrat.foundation.value.WindForce.BFT4;
import static org.tquadrat.foundation.value.WindForce.BFT5;
import static org.tquadrat.foundation.value.WindForce.BFT6;
import static org.tquadrat.foundation.value.WindForce.BFT7;
import static org.tquadrat.foundation.value.WindForce.BFT8;
import static org.tquadrat.foundation.value.WindForce.BFT9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.testutil.TestBaseClass;

/**
 *  <p>{@summary Some tests for the class
 *  {@link }WindForce}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TestWindForce.java 1336 2026-12-11 19:59:29Z tquadrat $
 */
@ClassVersion( sourceVersion = "$Id: TestWindForce.java 1336 2026-12-11 19:59:29Z tquadrat $" )
@DisplayName( "org.tquadrat.foundation.value.TestWindForce" )
public class TestWindForce extends TestBaseClass
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Compares the documented values for the maximum wind speed
     *  with the calculated ones.}</p>
     *
     *  @throws Exception Something went wrong unexpectedly.
     */
    @Test
    final void compareDocumentedWithCalculatedValues() throws Exception
    {
        skipThreadTest();

        assertEquals( new SpeedValue( METER_PER_SECOND, "0.1045" ), BFT0.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "0.2" ), BFT0.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "0.836" ), BFT1.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "1.5" ), BFT1.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "2.364565076287814921596423546878615056" ), BFT2.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "3.3" ), BFT2.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "4.343983425382744252166835424496726976" ), BFT3.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "5.4" ), BFT3.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "6.688" ), BFT4.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "8.9" ), BFT4.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "9.34676414594912093099034593529673368" ), BFT5.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "11.0" ), BFT5.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "12.2866405498004213405575769187247526" ), BFT6.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "14.0" ), BFT6.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "15.48293667234998413561545539029694952" ), BFT7.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "17.0" ), BFT7.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "18.91652061030251937277138837502892212" ), BFT8.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "21.0" ), BFT8.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "22.572" ), BFT9.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "24.0" ), BFT9.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "26.43664123900765121551075003145753084" ), BFT10.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "28.0" ), BFT10.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "30.49968157210825701246092144642364016" ), BFT11.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "33.0" ), BFT11.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "34.75186740306195401733468339597382584" ), BFT12.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "36.9" ), BFT12.getMaxSpeed() );

        assertEquals( new SpeedValue( METER_PER_SECOND, "39.1851312617426356376196967348693522" ), BFT13.getMediumSpeed() );
        assertEquals( new SpeedValue( METER_PER_SECOND, "113.2" ), BFT13.getMaxSpeed() );
    }   //  compareDocumentedWithCalculatedValues()

    /**
     *  <p>{@summary Tests
     *  {@link WindForce#printTable()}.}</p>
     */
    @Test
    final void testPrintTable()
    {
        skipThreadTest();

        final var expected = """
               0: Windstille          0 kn
               1: Leiser Zug          3 kn
               2: Leichte Brise       6 kn
               3: Schwache Brise     10 kn
               4: Mäßige Brise       17 kn
               5: Frische Brise      21 kn
               6: Starker Wind       27 kn
               7: Steifer Wind       33 kn
               8: Stürmischer Wind   41 kn
               9: Sturm              47 kn
              10: Schwerer Sturm     54 kn
              11: Orkanartiger Sturm 64 kn
              12: Orkan              72 kn\
            """;
        assertEquals( expected, WindForce.printTable() );
    }   //  testPrintTable()
}
//  class TestWindForce

/*
 *  End of File
 */