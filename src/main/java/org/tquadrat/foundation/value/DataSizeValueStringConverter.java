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
import java.util.ServiceLoader;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.StringConverter;
import org.tquadrat.foundation.util.stringconverter.DimensionedValueStringConverter;

/**
 *  <p>{@summary The implementation of
 *  {@link StringConverter}
 *  for
 *  {@link DataSizeValue}
 *  instances.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: DataSizeValueStringConverter.java 1334 2026-12-11 16:19:13Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: DataSizeValueStringConverter.java 1334 2026-12-11 16:19:13Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public class DataSizeValueStringConverter extends DimensionedValueStringConverter<DataSize, DataSizeValue>
{
        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class: {@value}.}</p>
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *  <p>{@summary An instance of this class.}</p>
     */
    public static final DataSizeValueStringConverter INSTANCE = new DataSizeValueStringConverter();

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    public DataSizeValueStringConverter() { super( DataSizeValue.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    protected final DataSizeValue createValue( final BigDecimal number, final DataSize dimension )
    {
        return new DataSizeValue( dimension, number );
    }   //  createValue()

    /**
     *  <p>{@summary This method is used by the
     *  {@link ServiceLoader}
     *  to obtain the instance for this
     *  {@link StringConverter}
     *  implementation.}</p>
     *
     *  @return The instance for this {@code StringConverter} implementation.
     */
    public static final DataSizeValueStringConverter provider() { return INSTANCE; }

    /**
     *  {@inheritDoc}
     */
    @Override
    protected DataSize unitFromSymbol( final String symbol )
    {
        return DataSize.forUnit( symbol );
    }   //  unitFromSymbol()
}
//  class DataSizeValueStringConverter

/*
 *  End of File
 */