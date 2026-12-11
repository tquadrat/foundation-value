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
import static org.tquadrat.foundation.lang.Objects.isNull;

import java.io.Serial;
import java.util.ServiceLoader;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.StringConverter;

/**
 *  <p>{@summary The implementation of
 *  {@link StringConverter}
 *  for
 *  {@link Name}
 *  values.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: NameStringConverter.java 1325 2026-12-07 10:43:12Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: NameStringConverter.java 1325 2026-12-07 10:43:12Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class NameStringConverter implements StringConverter<Name>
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
    public static final NameStringConverter INSTANCE = new NameStringConverter();

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    public NameStringConverter() {}

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Name fromString( final CharSequence source ) throws IllegalArgumentException
    {
        final var retValue = source instanceof final Name other
            ? other
            : isNull( source )
                ? null
                : new Name( source.toString() );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  fromString()

    /**
     *  <p>{@summary This method is used by the
     *  {@link ServiceLoader}
     *  to obtain the instance for this
     *  {@link StringConverter}
     *  implementation.}</p>
     *
     *  @return The instance for this {@code StringConverter} implementation.
     */
    public static final NameStringConverter provider() { return INSTANCE; }
}
//  class StringStringConverter

/*
 *  End of File
 */