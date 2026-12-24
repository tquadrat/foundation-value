/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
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

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.value.ElectricCharge.Unit.forUnit;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.util.stringconverter.DimensionedValueStringConverter;

/**
 *  <p>{@summary The implementation of
 *  {@link org.tquadrat.foundation.lang.StringConverter}
 *  for
 *  {@link ElectricCharge}
 *  instances.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: ElectricChargeStringConverter.java 1358 2026-12-24 16:44:14Z tquadrat $
 *  @since 0.25.18
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: ElectricChargeStringConverter.java 1358 2026-12-24 16:44:14Z tquadrat $" )
@API( status = STABLE, since = "0.25.18" )
public final class ElectricChargeStringConverter extends DimensionedValueStringConverter<ElectricCharge.Unit,ElectricCharge>
{
        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class:
     *  {@value}.}</p>
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *  <p>{@summary An instance of this class.}</p>
     */
    public static final ElectricChargeStringConverter INSTANCE = new ElectricChargeStringConverter();

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>>
     */
    public ElectricChargeStringConverter() { super( ElectricCharge.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final ElectricCharge createValue( final BigDecimal number, final ElectricCharge.Unit dimension )
    {
        return new ElectricCharge( dimension, number );
    }   //  createValue()

    /**
     *  <p>{@summary This method is used by the
     *  {@link java.util.ServiceLoader}
     *  to obtain the instance for this
     *  {@link org.tquadrat.foundation.lang.StringConverter}
     *  implementation.}</p>
     *
     *  @return The instance for this {@code StringConverter} implementation.
     */
    public static final ElectricChargeStringConverter provider() { return INSTANCE; }

    /**
     *  {@inheritDoc}
     */
    @Override
    protected ElectricCharge.Unit unitFromSymbol( final String symbol )
    {
        return forUnit( symbol );
    }   //  unitFromSymbol()
}
//  class ElectricChargeStringConverter

/*
 *  End of File
 */