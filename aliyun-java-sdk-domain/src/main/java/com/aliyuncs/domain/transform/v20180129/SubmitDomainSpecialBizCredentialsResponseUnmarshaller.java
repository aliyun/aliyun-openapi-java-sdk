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

import com.aliyuncs.domain.model.v20180129.SubmitDomainSpecialBizCredentialsResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class SubmitDomainSpecialBizCredentialsResponseUnmarshaller {

	public static SubmitDomainSpecialBizCredentialsResponse unmarshall(SubmitDomainSpecialBizCredentialsResponse submitDomainSpecialBizCredentialsResponse, UnmarshallerContext _ctx) {
		
		submitDomainSpecialBizCredentialsResponse.setRequestId(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.RequestId"));
		submitDomainSpecialBizCredentialsResponse.setAllowRetry(_ctx.booleanValue("SubmitDomainSpecialBizCredentialsResponse.AllowRetry"));
		submitDomainSpecialBizCredentialsResponse.setSynchro(_ctx.booleanValue("SubmitDomainSpecialBizCredentialsResponse.Synchro"));
		submitDomainSpecialBizCredentialsResponse.setErrorMsg(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.ErrorMsg"));
		submitDomainSpecialBizCredentialsResponse.setHttpStatusCode(_ctx.integerValue("SubmitDomainSpecialBizCredentialsResponse.HttpStatusCode"));
		submitDomainSpecialBizCredentialsResponse.setDynamicCode(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.DynamicCode"));
		submitDomainSpecialBizCredentialsResponse.setDynamicMessage(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.DynamicMessage"));
		submitDomainSpecialBizCredentialsResponse.setErrorCode(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.ErrorCode"));
		submitDomainSpecialBizCredentialsResponse.setSuccess(_ctx.booleanValue("SubmitDomainSpecialBizCredentialsResponse.Success"));
		submitDomainSpecialBizCredentialsResponse.setAppName(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.AppName"));

		List<String> errorArgs = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("SubmitDomainSpecialBizCredentialsResponse.ErrorArgs.Length"); i++) {
			errorArgs.add(_ctx.stringValue("SubmitDomainSpecialBizCredentialsResponse.ErrorArgs["+ i +"]"));
		}
		submitDomainSpecialBizCredentialsResponse.setErrorArgs(errorArgs);
	 
	 	return submitDomainSpecialBizCredentialsResponse;
	}
}