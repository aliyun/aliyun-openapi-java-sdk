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

import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizDetailResponse;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizDetailResponse.Module;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredential;
import com.aliyuncs.domain.model.v20180129.QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryDomainSpecialBizDetailResponseUnmarshaller {

	public static QueryDomainSpecialBizDetailResponse unmarshall(QueryDomainSpecialBizDetailResponse queryDomainSpecialBizDetailResponse, UnmarshallerContext _ctx) {
		
		queryDomainSpecialBizDetailResponse.setRequestId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.RequestId"));
		queryDomainSpecialBizDetailResponse.setAllowRetry(_ctx.booleanValue("QueryDomainSpecialBizDetailResponse.AllowRetry"));
		queryDomainSpecialBizDetailResponse.setSynchro(_ctx.booleanValue("QueryDomainSpecialBizDetailResponse.Synchro"));
		queryDomainSpecialBizDetailResponse.setErrorMsg(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.ErrorMsg"));
		queryDomainSpecialBizDetailResponse.setHttpStatusCode(_ctx.integerValue("QueryDomainSpecialBizDetailResponse.HttpStatusCode"));
		queryDomainSpecialBizDetailResponse.setDynamicCode(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.DynamicCode"));
		queryDomainSpecialBizDetailResponse.setDynamicMessage(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.DynamicMessage"));
		queryDomainSpecialBizDetailResponse.setErrorCode(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.ErrorCode"));
		queryDomainSpecialBizDetailResponse.setSuccess(_ctx.booleanValue("QueryDomainSpecialBizDetailResponse.Success"));
		queryDomainSpecialBizDetailResponse.setAppName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.AppName"));

		List<String> errorArgs = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainSpecialBizDetailResponse.ErrorArgs.Length"); i++) {
			errorArgs.add(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.ErrorArgs["+ i +"]"));
		}
		queryDomainSpecialBizDetailResponse.setErrorArgs(errorArgs);

		Module module = new Module();
		module.setStatus(_ctx.integerValue("QueryDomainSpecialBizDetailResponse.Module.Status"));
		module.setAuditMsg(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.AuditMsg"));
		module.setDomainName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainName"));
		module.setBizNo(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.BizNo"));
		module.setCreateTime(_ctx.longValue("QueryDomainSpecialBizDetailResponse.Module.CreateTime"));
		module.setGmtModified(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.GmtModified"));
		module.setSaleId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.SaleId"));
		module.setBizType(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.BizType"));
		module.setProductId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.ProductId"));
		module.setOrderId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.OrderId"));
		module.setBizStatus(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.BizStatus"));
		module.setStatusDesc(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.StatusDesc"));
		module.setGmtCreate(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.GmtCreate"));
		module.setUserId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.UserId"));
		module.setUpdateTime(_ctx.longValue("QueryDomainSpecialBizDetailResponse.Module.UpdateTime"));
		module.setBizName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.BizName"));
		module.setId(_ctx.longValue("QueryDomainSpecialBizDetailResponse.Module.Id"));

		DomainSpecialBizContact domainSpecialBizContact = new DomainSpecialBizContact();
		domainSpecialBizContact.setCVenu(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CVenu"));
		domainSpecialBizContact.setEName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.EName"));
		domainSpecialBizContact.setEmail(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.Email"));
		domainSpecialBizContact.setRegistrantId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.RegistrantId"));
		domainSpecialBizContact.setVspContactId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.VspContactId"));
		domainSpecialBizContact.setPostalcode(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.Postalcode"));
		domainSpecialBizContact.setCCity(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CCity"));
		domainSpecialBizContact.setFaxArea(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.FaxArea"));
		domainSpecialBizContact.setTelArea(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.TelArea"));
		domainSpecialBizContact.setEProvince(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.EProvince"));
		domainSpecialBizContact.setFaxExt(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.FaxExt"));
		domainSpecialBizContact.setRegType(_ctx.integerValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.RegType"));
		domainSpecialBizContact.setECompany(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.ECompany"));
		domainSpecialBizContact.setCCountry(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CCountry"));
		domainSpecialBizContact.setMobile(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.Mobile"));
		domainSpecialBizContact.setEVenu(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.EVenu"));
		domainSpecialBizContact.setFaxMain(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.FaxMain"));
		domainSpecialBizContact.setTelMain(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.TelMain"));
		domainSpecialBizContact.setCCompany(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CCompany"));
		domainSpecialBizContact.setCProvince(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CProvince"));
		domainSpecialBizContact.setExtend(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.Extend"));
		domainSpecialBizContact.setCName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.CName"));
		domainSpecialBizContact.setECity(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.ECity"));
		domainSpecialBizContact.setBizId(_ctx.longValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.BizId"));
		domainSpecialBizContact.setTelExt(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizContact.TelExt"));
		module.setDomainSpecialBizContact(domainSpecialBizContact);

		DomainSpecialOrderResult domainSpecialOrderResult = new DomainSpecialOrderResult();
		domainSpecialOrderResult.setOrderTime(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderTime"));
		domainSpecialOrderResult.setOrderStatus(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderStatus"));
		domainSpecialOrderResult.setActionType(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.ActionType"));
		domainSpecialOrderResult.setOrderCurrency(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderCurrency"));
		domainSpecialOrderResult.setOrderYear(_ctx.integerValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderYear"));
		domainSpecialOrderResult.setSubOrderId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.SubOrderId"));
		domainSpecialOrderResult.setOrderAmount(_ctx.doubleValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderAmount"));
		domainSpecialOrderResult.setSaleId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.SaleId"));
		domainSpecialOrderResult.setOrderId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialOrderResult.OrderId"));
		module.setDomainSpecialOrderResult(domainSpecialOrderResult);

		List<DomainSpecialBizCredential> domainSpecialBizCredentials = new ArrayList<DomainSpecialBizCredential>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials.Length"); i++) {
			DomainSpecialBizCredential domainSpecialBizCredential = new DomainSpecialBizCredential();
			domainSpecialBizCredential.setHolderCert(_ctx.integerValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].HolderCert"));
			domainSpecialBizCredential.setCredentialUrl(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialUrl"));
			domainSpecialBizCredential.setDomainName(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].DomainName"));
			domainSpecialBizCredential.setCredentialType(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialType"));
			domainSpecialBizCredential.setSaleId(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].SaleId"));
			domainSpecialBizCredential.setBizId(_ctx.longValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].BizId"));
			domainSpecialBizCredential.setCredentialNo(_ctx.stringValue("QueryDomainSpecialBizDetailResponse.Module.DomainSpecialBizCredentials["+ i +"].CredentialNo"));

			domainSpecialBizCredentials.add(domainSpecialBizCredential);
		}
		module.setDomainSpecialBizCredentials(domainSpecialBizCredentials);
		queryDomainSpecialBizDetailResponse.setModule(module);
	 
	 	return queryDomainSpecialBizDetailResponse;
	}
}