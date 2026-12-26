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

package org.tquadrat.foundation.value.internal;

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.i18n.I18nUtil.loadResourceBundle;
import static org.tquadrat.foundation.i18n.I18nUtil.retrieveText;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.annotation.UtilityClass;
import org.tquadrat.foundation.exception.PrivateConstructorForStaticClassCalledError;
import org.tquadrat.foundation.i18n.BaseBundleName;

/**
 *  <p>{@summary Internal utilities for the value module.}</p>
 *
 *  @version $Id: Tools.java 1360 2026-12-25 17:23:50Z tquadrat $
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @UMLGraph.link
 *  @since 0.1.0
 */
@SuppressWarnings( "NewClassNamingConvention" )
@UtilityClass
@ClassVersion( sourceVersion = "$Id: Tools.java 1360 2026-12-25 17:23:50Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public final class Tools
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The base class for the resource bundle.}</p>
     */
    @BaseBundleName
    public static final String BASE_BUNDLE_NAME = "org.tquadrat.foundation.value.Texts";

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The resource bundle for this module.}</p>
     */
    private static final ResourceBundle m_ResourceBundle;

    static
    {
        final var module = Tools.class.getModule();
        try
        {
            m_ResourceBundle = loadResourceBundle( BASE_BUNDLE_NAME, module )
                .orElseThrow( () -> new MissingResourceException( "Cannot find ResourceBundle", BASE_BUNDLE_NAME, EMPTY_STRING ) );
        }
        catch( final MissingResourceException e )
        {
            throw new ExceptionInInitializerError( e );
        }
    }

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@noInstance}}</p>
     */
    private Tools() { throw new PrivateConstructorForStaticClassCalledError( Tools.class ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns the translation for the given enum name.}</p>
     *
     *  @param  <E> The type of the enum.
     *  @param  value   The enum value.
     *  @return The translation.
     */
    public static final <E extends Enum<?>> String retrieveName( final E value )
    {
        final var retValue = retrieveText( m_ResourceBundle, value );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  retrieveName()
}
//  class Tools

/*
 *  End of File
 */