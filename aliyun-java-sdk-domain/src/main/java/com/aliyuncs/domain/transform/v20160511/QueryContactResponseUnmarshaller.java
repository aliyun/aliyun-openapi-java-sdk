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

import com.aliyuncs.domain.model.v20160511.QueryContactResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryContactResponseUnmarshaller {

	public static QueryContactResponse unmarshall(QueryContactResponse queryContactResponse, UnmarshallerContext _ctx) {
		
		queryContactResponse.setRequestId(_ctx.stringValue("QueryContactResponse.RequestId"));
		queryContactResponse.setCVenu(_ctx.stringValue("QueryContactResponse.CVenu"));
		queryContactResponse.setEName(_ctx.stringValue("QueryContactResponse.EName"));
		queryContactResponse.setEmail(_ctx.stringValue("QueryContactResponse.Email"));
		queryContactResponse.setEProvince(_ctx.stringValue("QueryContactResponse.EProvince"));
		queryContactResponse.setRegType(_ctx.stringValue("QueryContactResponse.RegType"));
		queryContactResponse.setECompany(_ctx.stringValue("QueryContactResponse.ECompany"));
		queryContactResponse.setPostalCode(_ctx.stringValue("QueryContactResponse.PostalCode"));
		queryContactResponse.setCCountry(_ctx.stringValue("QueryContactResponse.CCountry"));
		queryContactResponse.setCreateDate(_ctx.stringValue("QueryContactResponse.CreateDate"));
		queryContactResponse.setEVenu(_ctx.stringValue("QueryContactResponse.EVenu"));
		queryContactResponse.setTelMain(_ctx.stringValue("QueryContactResponse.TelMain"));
		queryContactResponse.setUpdateDate(_ctx.stringValue("QueryContactResponse.UpdateDate"));
		queryContactResponse.setCCompany(_ctx.stringValue("QueryContactResponse.CCompany"));
		queryContactResponse.setCProvince(_ctx.stringValue("QueryContactResponse.CProvince"));
		queryContactResponse.setCName(_ctx.stringValue("QueryContactResponse.CName"));
		queryContactResponse.setECity(_ctx.stringValue("QueryContactResponse.ECity"));
		queryContactResponse.setCCity(_ctx.stringValue("QueryContactResponse.CCity"));
		queryContactResponse.setTelArea(_ctx.stringValue("QueryContactResponse.TelArea"));
		queryContactResponse.setTelExt(_ctx.stringValue("QueryContactResponse.TelExt"));
	 
	 	return queryContactResponse;
	}
}