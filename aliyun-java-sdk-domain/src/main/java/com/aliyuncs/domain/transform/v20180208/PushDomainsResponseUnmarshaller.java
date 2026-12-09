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

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20180208.PushDomainsResponse;
import com.aliyuncs.domain.model.v20180208.PushDomainsResponse.Module;
import com.aliyuncs.domain.model.v20180208.PushDomainsResponse.Module.PUSH失败结果;
import com.aliyuncs.transform.UnmarshallerContext;


public class PushDomainsResponseUnmarshaller {

	public static PushDomainsResponse unmarshall(PushDomainsResponse pushDomainsResponse, UnmarshallerContext _ctx) {
		
		pushDomainsResponse.setRequestId(_ctx.stringValue("PushDomainsResponse.RequestId"));

		Module module = new Module();
		module.setPushNo(_ctx.stringValue("PushDomainsResponse.Module.PushNo"));
		module.setOutBizId(_ctx.stringValue("PushDomainsResponse.Module.OutBizId"));
		module.setSuccess(_ctx.booleanValue("PushDomainsResponse.Module.Success"));

		List<String> successDomains = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("PushDomainsResponse.Module.SuccessDomains.Length"); i++) {
			successDomains.add(_ctx.stringValue("PushDomainsResponse.Module.SuccessDomains["+ i +"]"));
		}
		module.setSuccessDomains(successDomains);

		List<PUSH失败结果> failedResults = new ArrayList<PUSH失败结果>();
		for (int i = 0; i < _ctx.lengthValue("PushDomainsResponse.Module.FailedResults.Length"); i++) {
			PUSH失败结果 pUSH失败结果 = new PUSH失败结果();
			pUSH失败结果.setDomainName(_ctx.stringValue("PushDomainsResponse.Module.FailedResults["+ i +"].DomainName"));
			pUSH失败结果.setErrorMsg(_ctx.stringValue("PushDomainsResponse.Module.FailedResults["+ i +"].ErrorMsg"));
			pUSH失败结果.setErrorCode(_ctx.stringValue("PushDomainsResponse.Module.FailedResults["+ i +"].ErrorCode"));

			failedResults.add(pUSH失败结果);
		}
		module.setFailedResults(failedResults);
		pushDomainsResponse.setModule(module);
	 
	 	return pushDomainsResponse;
	}
}