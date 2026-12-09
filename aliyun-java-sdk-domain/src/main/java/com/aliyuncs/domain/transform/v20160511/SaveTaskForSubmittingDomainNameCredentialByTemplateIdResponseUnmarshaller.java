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

package com.aliyuncs.domain.transform.v20160511;

import com.aliyuncs.domain.model.v20160511.SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponseUnmarshaller {

	public static SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse unmarshall(SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse saveTaskForSubmittingDomainNameCredentialByTemplateIdResponse, UnmarshallerContext _ctx) {
		
		saveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.setRequestId(_ctx.stringValue("SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.RequestId"));
		saveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.setTaskNo(_ctx.stringValue("SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.TaskNo"));
		saveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.setSuccess(_ctx.booleanValue("SaveTaskForSubmittingDomainNameCredentialByTemplateIdResponse.Success"));
	 
	 	return saveTaskForSubmittingDomainNameCredentialByTemplateIdResponse;
	}
}