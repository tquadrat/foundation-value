/*
 * ============================================================================
 * Copyright © 2002-2027 by Thomas Thrien.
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

import org.tquadrat.foundation.value.AccelerationStringConverter;
import org.tquadrat.foundation.value.AreaStringConverter;
import org.tquadrat.foundation.value.DataSizeStringConverter;
import org.tquadrat.foundation.value.ElectricChargeStringConverter;
import org.tquadrat.foundation.value.ElectricalCurrentStringConverter;
import org.tquadrat.foundation.value.EmailAddressStringConverter;
import org.tquadrat.foundation.value.EnergyStringConverter;
import org.tquadrat.foundation.value.ForceStringConverter;
import org.tquadrat.foundation.value.FrequencyStringConverter;
import org.tquadrat.foundation.value.IBANStringConverter;
import org.tquadrat.foundation.value.KVNRStringConverter;
import org.tquadrat.foundation.value.LengthStringConverter;
import org.tquadrat.foundation.value.MassStringConverter;
import org.tquadrat.foundation.value.NameStringConverter;
import org.tquadrat.foundation.value.PowerStringConverter;
import org.tquadrat.foundation.value.PressureStringConverter;
import org.tquadrat.foundation.value.SpeedStringConverter;
import org.tquadrat.foundation.value.TaxIDGermanStringConverter;
import org.tquadrat.foundation.value.TemperatureStringConverter;
import org.tquadrat.foundation.value.TimeStringConverter;
import org.tquadrat.foundation.value.VelocityStringConverter;
import org.tquadrat.foundation.value.VoltageStringConverter;
import org.tquadrat.foundation.value.VolumeStringConverter;

/**
 *  <p>{@summary The module for the definition of value classes for the
 *  Foundation Library.}</p>
 *
 *  @provides   org.tquadrat.foundation.lang.StringConverter    Implementations
 *      of String converters.
 *
 *  @todo task.list
 */
module org.tquadrat.foundation.value
{
    requires java.base;
    requires transitive org.tquadrat.foundation.util;
    requires org.tquadrat.foundation.i18n;
    requires org.tquadrat.foundation.inifile;

    //---* Common Use *--------------------------------------------------------
    exports org.tquadrat.foundation.value;

    provides org.tquadrat.foundation.lang.StringConverter with
        AccelerationStringConverter,
        AreaStringConverter,
        DataSizeStringConverter,
        ElectricalCurrentStringConverter,
        ElectricChargeStringConverter,
        EmailAddressStringConverter,
        EnergyStringConverter,
        ForceStringConverter,
        FrequencyStringConverter,
        IBANStringConverter,
        KVNRStringConverter,
        LengthStringConverter,
        MassStringConverter,
        NameStringConverter,
        PowerStringConverter,
        PressureStringConverter,
        SpeedStringConverter,
        TaxIDGermanStringConverter,
        TemperatureStringConverter,
        TimeStringConverter,
        VelocityStringConverter,
        VoltageStringConverter,
        VolumeStringConverter;
}

/*
 *  End of File
 */