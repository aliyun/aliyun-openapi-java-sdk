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

import com.aliyuncs.domain.model.v20160511.CheckDomainResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class CheckDomainResponseUnmarshaller {

	public static CheckDomainResponse unmarshall(CheckDomainResponse checkDomainResponse, UnmarshallerContext _ctx) {
		
		checkDomainResponse.setRequestId(_ctx.stringValue("CheckDomainResponse.RequestId"));
		checkDomainResponse.setFeeFee(_ctx.stringValue("CheckDomainResponse.FeeFee"));
		checkDomainResponse.setAvail(_ctx.integerValue("CheckDomainResponse.Avail"));
		checkDomainResponse.setRmbFee(_ctx.stringValue("CheckDomainResponse.RmbFee"));
		checkDomainResponse.setFeeCommand(_ctx.stringValue("CheckDomainResponse.FeeCommand"));
		checkDomainResponse.setFeePeriod(_ctx.integerValue("CheckDomainResponse.FeePeriod"));
		checkDomainResponse.setReason(_ctx.stringValue("CheckDomainResponse.Reason"));
		checkDomainResponse.setFeeCurrency(_ctx.stringValue("CheckDomainResponse.FeeCurrency"));
		checkDomainResponse.setName(_ctx.stringValue("CheckDomainResponse.Name"));
	 
	 	return checkDomainResponse;
	}
}