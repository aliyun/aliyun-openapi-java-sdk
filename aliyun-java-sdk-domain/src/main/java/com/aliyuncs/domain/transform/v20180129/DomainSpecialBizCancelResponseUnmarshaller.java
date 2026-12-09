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

package com.aliyuncs.domain.transform.v20180129;

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20180129.DomainSpecialBizCancelResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class DomainSpecialBizCancelResponseUnmarshaller {

	public static DomainSpecialBizCancelResponse unmarshall(DomainSpecialBizCancelResponse domainSpecialBizCancelResponse, UnmarshallerContext _ctx) {
		
		domainSpecialBizCancelResponse.setRequestId(_ctx.stringValue("DomainSpecialBizCancelResponse.RequestId"));
		domainSpecialBizCancelResponse.setAllowRetry(_ctx.booleanValue("DomainSpecialBizCancelResponse.AllowRetry"));
		domainSpecialBizCancelResponse.setSynchro(_ctx.booleanValue("DomainSpecialBizCancelResponse.Synchro"));
		domainSpecialBizCancelResponse.setErrorMsg(_ctx.stringValue("DomainSpecialBizCancelResponse.ErrorMsg"));
		domainSpecialBizCancelResponse.setHttpStatusCode(_ctx.integerValue("DomainSpecialBizCancelResponse.HttpStatusCode"));
		domainSpecialBizCancelResponse.setDynamicCode(_ctx.stringValue("DomainSpecialBizCancelResponse.DynamicCode"));
		domainSpecialBizCancelResponse.setDynamicMessage(_ctx.stringValue("DomainSpecialBizCancelResponse.DynamicMessage"));
		domainSpecialBizCancelResponse.setErrorCode(_ctx.stringValue("DomainSpecialBizCancelResponse.ErrorCode"));
		domainSpecialBizCancelResponse.setSuccess(_ctx.booleanValue("DomainSpecialBizCancelResponse.Success"));
		domainSpecialBizCancelResponse.setAppName(_ctx.stringValue("DomainSpecialBizCancelResponse.AppName"));

		List<String> errorArgs = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("DomainSpecialBizCancelResponse.ErrorArgs.Length"); i++) {
			errorArgs.add(_ctx.stringValue("DomainSpecialBizCancelResponse.ErrorArgs["+ i +"]"));
		}
		domainSpecialBizCancelResponse.setErrorArgs(errorArgs);
	 
	 	return domainSpecialBizCancelResponse;
	}
}