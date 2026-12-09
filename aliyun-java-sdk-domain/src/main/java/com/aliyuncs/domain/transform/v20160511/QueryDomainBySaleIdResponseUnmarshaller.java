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

import com.aliyuncs.domain.model.v20160511.QueryDomainBySaleIdResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryDomainBySaleIdResponseUnmarshaller {

	public static QueryDomainBySaleIdResponse unmarshall(QueryDomainBySaleIdResponse queryDomainBySaleIdResponse, UnmarshallerContext _ctx) {
		
		queryDomainBySaleIdResponse.setChineseHolder(_ctx.stringValue("QueryDomainBySaleIdResponse.ChineseHolder"));
		queryDomainBySaleIdResponse.setCreationDate(_ctx.stringValue("QueryDomainBySaleIdResponse.CreationDate"));
		queryDomainBySaleIdResponse.setDomainName(_ctx.stringValue("QueryDomainBySaleIdResponse.DomainName"));
		queryDomainBySaleIdResponse.setSaleId(_ctx.stringValue("QueryDomainBySaleIdResponse.SaleId"));
		queryDomainBySaleIdResponse.setPremium(_ctx.booleanValue("QueryDomainBySaleIdResponse.Premium"));
		queryDomainBySaleIdResponse.setHolderEmail(_ctx.stringValue("QueryDomainBySaleIdResponse.HolderEmail"));
		queryDomainBySaleIdResponse.setDomainRegType(_ctx.stringValue("QueryDomainBySaleIdResponse.DomainRegType"));
		queryDomainBySaleIdResponse.setEnglishHolder(_ctx.stringValue("QueryDomainBySaleIdResponse.EnglishHolder"));
		queryDomainBySaleIdResponse.setEnglishContactPerson(_ctx.stringValue("QueryDomainBySaleIdResponse.EnglishContactPerson"));
		queryDomainBySaleIdResponse.setRemark(_ctx.stringValue("QueryDomainBySaleIdResponse.Remark"));
		queryDomainBySaleIdResponse.setTransferLock(_ctx.stringValue("QueryDomainBySaleIdResponse.TransferLock"));
		queryDomainBySaleIdResponse.setExpirationDate(_ctx.stringValue("QueryDomainBySaleIdResponse.ExpirationDate"));
		queryDomainBySaleIdResponse.setTransferOutStatus(_ctx.stringValue("QueryDomainBySaleIdResponse.TransferOutStatus"));
		queryDomainBySaleIdResponse.setUserId(_ctx.stringValue("QueryDomainBySaleIdResponse.UserId"));
		queryDomainBySaleIdResponse.setChineseContactPerson(_ctx.stringValue("QueryDomainBySaleIdResponse.ChineseContactPerson"));
		queryDomainBySaleIdResponse.setSafetyLock(_ctx.stringValue("QueryDomainBySaleIdResponse.SafetyLock"));
		queryDomainBySaleIdResponse.setEmailVerificationClientHold(_ctx.booleanValue("QueryDomainBySaleIdResponse.EmailVerificationClientHold"));
		queryDomainBySaleIdResponse.setEmailVerificationStatus(_ctx.integerValue("QueryDomainBySaleIdResponse.EmailVerificationStatus"));
		queryDomainBySaleIdResponse.setWhoisProtected(_ctx.booleanValue("QueryDomainBySaleIdResponse.WhoisProtected"));

		List<String> dnsList = new ArrayList<String>();
		for (int i = 0; i < _ctx.lengthValue("QueryDomainBySaleIdResponse.DnsList.Length"); i++) {
			dnsList.add(_ctx.stringValue("QueryDomainBySaleIdResponse.DnsList["+ i +"]"));
		}
		queryDomainBySaleIdResponse.setDnsList(dnsList);
	 
	 	return queryDomainBySaleIdResponse;
	}
}