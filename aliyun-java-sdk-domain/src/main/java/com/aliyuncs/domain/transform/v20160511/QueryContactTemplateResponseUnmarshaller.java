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

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20160511.QueryContactTemplateResponse;
import com.aliyuncs.domain.model.v20160511.QueryContactTemplateResponse.ContactTemplate;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryContactTemplateResponseUnmarshaller {

	public static QueryContactTemplateResponse unmarshall(QueryContactTemplateResponse queryContactTemplateResponse, UnmarshallerContext _ctx) {
		
		queryContactTemplateResponse.setRequestId(_ctx.stringValue("QueryContactTemplateResponse.RequestId"));
		queryContactTemplateResponse.setPrePage(_ctx.booleanValue("QueryContactTemplateResponse.PrePage"));
		queryContactTemplateResponse.setCurrentPageNum(_ctx.integerValue("QueryContactTemplateResponse.CurrentPageNum"));
		queryContactTemplateResponse.setPageSize(_ctx.integerValue("QueryContactTemplateResponse.PageSize"));
		queryContactTemplateResponse.setTotalPageNum(_ctx.integerValue("QueryContactTemplateResponse.TotalPageNum"));
		queryContactTemplateResponse.setTotalItemNum(_ctx.integerValue("QueryContactTemplateResponse.TotalItemNum"));
		queryContactTemplateResponse.setNextPage(_ctx.booleanValue("QueryContactTemplateResponse.NextPage"));

		List<ContactTemplate> contactTemplates = new ArrayList<ContactTemplate>();
		for (int i = 0; i < _ctx.lengthValue("QueryContactTemplateResponse.ContactTemplates.Length"); i++) {
			ContactTemplate contactTemplate = new ContactTemplate();
			contactTemplate.setCVenu(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CVenu"));
			contactTemplate.setEName(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].EName"));
			contactTemplate.setEmail(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].Email"));
			contactTemplate.setEProvince(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].EProvince"));
			contactTemplate.setRegType(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].RegType"));
			contactTemplate.setCreateTime(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CreateTime"));
			contactTemplate.setECompany(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].ECompany"));
			contactTemplate.setPostalCode(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].PostalCode"));
			contactTemplate.setCCountry(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CCountry"));
			contactTemplate.setEVenu(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].EVenu"));
			contactTemplate.setTelMain(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].TelMain"));
			contactTemplate.setAuditStatus(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].AuditStatus"));
			contactTemplate.setCCompany(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CCompany"));
			contactTemplate.setCProvince(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CProvince"));
			contactTemplate.setContactTemplateId(_ctx.longValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].ContactTemplateId"));
			contactTemplate.setUserId(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].UserId"));
			contactTemplate.setUpdateTime(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].UpdateTime"));
			contactTemplate.setCName(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CName"));
			contactTemplate.setEmailVerificationStatus(_ctx.integerValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].EmailVerificationStatus"));
			contactTemplate.setECity(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].ECity"));
			contactTemplate.setCCity(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].CCity"));
			contactTemplate.setDefaultTemplate(_ctx.booleanValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].DefaultTemplate"));
			contactTemplate.setTelArea(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].TelArea"));
			contactTemplate.setTelExt(_ctx.stringValue("QueryContactTemplateResponse.ContactTemplates["+ i +"].TelExt"));

			contactTemplates.add(contactTemplate);
		}
		queryContactTemplateResponse.setContactTemplates(contactTemplates);
	 
	 	return queryContactTemplateResponse;
	}
}