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

import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizInfoByDomainResponse;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizInfoByDomainResponse.Module;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredential;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryDomainSpecialBizInfoByDomainResponseUnmarshaller {

	public static QueryDomainSpecialBizInfoByDomainResponse unmarshall(QueryDomainSpecialBizInfoByDomainResponse queryDomainSpecialBizInfoByDomainResponse, UnmarshallerContext _ctx) {
		
		queryDomainSpecialBizInfoByDomainResponse.setRequestId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.RequestId"));
		queryDomainSpecialBizInfoByDomainResponse.setAllowRetry(_ctx.booleanValue("QueryDomainSpecialBizInfoByDomainResponse.AllowRetry"));
		queryDomainSpecialBizInfoByDomainResponse.setSynchro(_ctx.booleanValue("QueryDomainSpecialBizInfoByDomainResponse.Synchro"));
		queryDomainSpecialBizInfoByDomainResponse.setErrorMsg(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.ErrorMsg"));
		queryDomainSpecialBizInfoByDomainResponse.setHttpStatusCode(_ctx.integerValue("QueryDomainSpecialBizInfoByDomainResponse.HttpStatusCode"));
		queryDomainSpecialBizInfoByDomainResponse.setDynamicCode(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.DynamicCode"));
		queryDomainSpecialBizInfoByDomainResponse.setDynamicMessage(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.DynamicMessage"));
		queryDomainSpecialBizInfoByDomainResponse.setErrorCode(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.ErrorCode"));
		queryDomainSpecialBizInfoByDomainResponse.setSuccess(_ctx.booleanValue("QueryDomainSpecialBizInfoByDomainResponse.Success"));
		queryDomainSpecialBizInfoByDomainResponse.setAppName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.AppName"));

		List<String> errorArgs = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainSpecialBizInfoByDomainResponse.ErrorArgs.Length"); i++) {
			errorArgs.add(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.ErrorArgs["+ i +"]"));
		}
		queryDomainSpecialBizInfoByDomainResponse.setErrorArgs(errorArgs);

		Module module = new Module();
		module.setStatus(_ctx.integerValue("QueryDomainSpecialBizInfoByDomainResponse.Module.Status"));
		module.setAuditMsg(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.AuditMsg"));
		module.setDomainName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainName"));
		module.setBizNo(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.BizNo"));
		module.setCreateTime(_ctx.longValue("QueryDomainSpecialBizInfoByDomainResponse.Module.CreateTime"));
		module.setGmtModified(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.GmtModified"));
		module.setSaleId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.SaleId"));
		module.setBizType(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.BizType"));
		module.setProductId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.ProductId"));
		module.setOrderId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.OrderId"));
		module.setBizStatus(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.BizStatus"));
		module.setStatusDesc(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.StatusDesc"));
		module.setGmtCreate(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.GmtCreate"));
		module.setUserId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.UserId"));
		module.setUpdateTime(_ctx.longValue("QueryDomainSpecialBizInfoByDomainResponse.Module.UpdateTime"));
		module.setBizName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.BizName"));
		module.setId(_ctx.longValue("QueryDomainSpecialBizInfoByDomainResponse.Module.Id"));

		DomainSpecialBizContact domainSpecialBizContact = new DomainSpecialBizContact();
		domainSpecialBizContact.setCVenu(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CVenu"));
		domainSpecialBizContact.setEName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.EName"));
		domainSpecialBizContact.setEmail(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.Email"));
		domainSpecialBizContact.setRegistrantId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.RegistrantId"));
		domainSpecialBizContact.setVspContactId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.VspContactId"));
		domainSpecialBizContact.setPostalcode(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.Postalcode"));
		domainSpecialBizContact.setCCity(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CCity"));
		domainSpecialBizContact.setFaxArea(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.FaxArea"));
		domainSpecialBizContact.setTelArea(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.TelArea"));
		domainSpecialBizContact.setEProvince(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.EProvince"));
		domainSpecialBizContact.setFaxExt(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.FaxExt"));
		domainSpecialBizContact.setRegType(_ctx.integerValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.RegType"));
		domainSpecialBizContact.setECompany(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.ECompany"));
		domainSpecialBizContact.setCCountry(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CCountry"));
		domainSpecialBizContact.setMobile(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.Mobile"));
		domainSpecialBizContact.setEVenu(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.EVenu"));
		domainSpecialBizContact.setFaxMain(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.FaxMain"));
		domainSpecialBizContact.setTelMain(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.TelMain"));
		domainSpecialBizContact.setCCompany(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CCompany"));
		domainSpecialBizContact.setCProvince(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CProvince"));
		domainSpecialBizContact.setExtend(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.Extend"));
		domainSpecialBizContact.setCName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.CName"));
		domainSpecialBizContact.setECity(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.ECity"));
		domainSpecialBizContact.setBizId(_ctx.longValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.BizId"));
		domainSpecialBizContact.setTelExt(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizContact.TelExt"));
		module.setDomainSpecialBizContact(domainSpecialBizContact);

		List<DomainSpecialBizCredential> domainSpecialBizCredentials = new ArrayList<DomainSpecialBizCredential>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials.Length"); i++) {
			DomainSpecialBizCredential domainSpecialBizCredential = new DomainSpecialBizCredential();
			domainSpecialBizCredential.setHolderCert(_ctx.integerValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].HolderCert"));
			domainSpecialBizCredential.setCredentialUrl(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialUrl"));
			domainSpecialBizCredential.setDomainName(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].DomainName"));
			domainSpecialBizCredential.setCredentialType(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialType"));
			domainSpecialBizCredential.setSaleId(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].SaleId"));
			domainSpecialBizCredential.setBizId(_ctx.longValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].BizId"));
			domainSpecialBizCredential.setCredentialNo(_ctx.stringValue("QueryDomainSpecialBizInfoByDomainResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialNo"));

			domainSpecialBizCredentials.add(domainSpecialBizCredential);
		}
		module.setDomainSpecialBizCredentials(domainSpecialBizCredentials);
		queryDomainSpecialBizInfoByDomainResponse.setModule(module);
	 
	 	return queryDomainSpecialBizInfoByDomainResponse;
	}
}