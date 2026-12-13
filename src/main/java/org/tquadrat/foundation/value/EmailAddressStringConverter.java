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
 *  {@link EmailAddress}
 *  values.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: EmailAddressStringConverter.java 1337 2026-12-13 16:04:22Z tquadrat $
 *  @since 0.25.17
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: EmailAddressStringConverter.java 1337 2026-12-13 16:04:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public final class EmailAddressStringConverter implements StringConverter<EmailAddress>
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
    public static final EmailAddressStringConverter INSTANCE = new EmailAddressStringConverter();

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     */
    public EmailAddressStringConverter() {}

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final EmailAddress fromString( final CharSequence source ) throws IllegalArgumentException
    {
        final var retValue = source instanceof final EmailAddress other
            ? other
            : isNull( source )
                ? null
                : new EmailAddress( source.toString() );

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
    public static final EmailAddressStringConverter provider() { return INSTANCE; }
}
//  class IBANStringConverter

/*
 *  End of File
 */