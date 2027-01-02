/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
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

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.value.Speed.Unit.METER_PER_SECOND;

import java.io.Serial;
import java.math.BigDecimal;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.value.ValueBase;
import org.tquadrat.foundation.value.Speed.Unit;

/**
 *  <p>{@summary A value class for vectorial speeds (velocities).}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $
 *  @since 0.25.18
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: Speed.java 1361 2026-12-26 17:01:22Z tquadrat $" )
@API( status = STABLE, since = "0.25.18" )
public final class Velocity extends ValueBase<Speed.Unit,Velocity>
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary Zero velocity.}</p>
     */
    public static final Velocity ZERO_VELOCITY = new Velocity( METER_PER_SECOND, BigDecimal.ZERO );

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
    private static final long serialVersionUID = 1729884766468723788L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  other   The other instance that will be copied.
     *  @param  dimension   The dimension.
     */
    @SuppressWarnings( "unused" )
    private Velocity( final Velocity other, final Unit dimension )
    {
        super( other, dimension );
    }   //  Velocity()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public Velocity( final Unit dimension, final BigDecimal value )
    {
        super( dimension, value, null );
    }   //  Velocity()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     */
    public Velocity( final Unit dimension, final String value ) throws NumberFormatException
    {
        super( dimension, value, null );
    }   //  Velocity()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  dimension   The dimension.
     *  @param  value   The value.
     */
    public <N extends Number> Velocity( final Unit dimension, final N value )
    {
        super( dimension, value, null );
    }   //  Velocity()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  dimension   The dimension.
     *  @param  distance    The travelled distance.
     *  @param  time    The time for travelling the given distance.
     */
    @SuppressWarnings( "UseOfConcreteClass" )
    public Velocity( final Unit dimension, final Length distance, final Time time )
    {
        super( dimension, requireNonNullArgument( distance, "distance" ).baseValue().divide( requireNonNullArgument( time, "time" ).baseValue(), CALCULATION_MATH_CONTEXT ), null );
    }   //  Velocity()

    /**
     *  <p>{@summary Converts the given
     *  {@linkplain Speed speed}
     *  to a velocity.}</p>
     *
     *  @param  speed   The speed.
     */
    public Velocity( final Speed speed )
    {
        this( requireNonNullArgument( speed, "speed" ).getUnit(), speed.value() );
    }   //  Velocity()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final Velocity clone()
    {
        final var retValue = super.clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()
}
//  class Velocity

/*
 *  End of File
 */