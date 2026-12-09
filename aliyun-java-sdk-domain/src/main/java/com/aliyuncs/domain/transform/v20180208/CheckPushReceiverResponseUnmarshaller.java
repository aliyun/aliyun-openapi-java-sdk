/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.domain.transform.v20180208;

import com.aliyuncs.domain.model.v20180208.CheckPushReceiverResponse;
import com.aliyuncs.domain.model.v20180208.CheckPushReceiverResponse.Module;
import com.aliyuncs.transform.UnmarshallerContext;


public class CheckPushReceiverResponseUnmarshaller {

	public static CheckPushReceiverResponse unmarshall(CheckPushReceiverResponse checkPushReceiverResponse, UnmarshallerContext _ctx) {
		
		checkPushReceiverResponse.setRequestId(_ctx.stringValue("CheckPushReceiverResponse.RequestId"));

		Module module = new Module();
		module.setCanReceivePush(_ctx.booleanValue("CheckPushReceiverResponse.Module.CanReceivePush"));
		module.setMaskedMobile(_ctx.stringValue("CheckPushReceiverResponse.Module.MaskedMobile"));
		module.setReasonCode(_ctx.stringValue("CheckPushReceiverResponse.Module.ReasonCode"));
		checkPushReceiverResponse.setModule(module);
	 
	 	return checkPushReceiverResponse;
	}
}