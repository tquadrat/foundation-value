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

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.util.stringconverter.DimensionedValueStringConverter;
import org.tquadrat.foundation.value.Temperature.Unit;

/**
 *  <p>{@summary The implementation of
 *  {@link org.tquadrat.foundation.lang.StringConverter}
 *  for
 *  {@link Temperature}
 *  instances.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TemperatureStringConverter.java 1354 2026-12-20 16:10:30Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: TemperatureStringConverter.java 1354 2026-12-20 16:10:30Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class TemperatureStringConverter extends DimensionedValueStringConverter<Unit,Temperature>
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
    public static final TemperatureStringConverter INSTANCE = new TemperatureStringConverter();

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    public TemperatureStringConverter() { super( Temperature.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final Temperature createValue( final BigDecimal number, final Unit dimension )
    {
        return new Temperature( dimension, number );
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
    public static final TemperatureStringConverter provider() { return INSTANCE; }

    /**
     *  {@inheritDoc}
     */
    @Override
    protected Unit unitFromSymbol( final String symbol )
    {
        return Unit.forUnit( symbol );
    }   //  unitFromSymbol()
}
//  class TemperatureStringConverter

/*
 *  End of File
 */