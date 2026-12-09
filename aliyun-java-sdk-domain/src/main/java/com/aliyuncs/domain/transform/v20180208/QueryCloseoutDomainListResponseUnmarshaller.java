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

import com.aliyuncs.domain.model.v20180208.QueryCloseoutDomainListResponse;
import com.aliyuncs.domain.model.v20180208.QueryCloseoutDomainListResponse.CloseoutData;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryCloseoutDomainListResponseUnmarshaller {

	public static QueryCloseoutDomainListResponse unmarshall(QueryCloseoutDomainListResponse queryCloseoutDomainListResponse, UnmarshallerContext _ctx) {
		
		queryCloseoutDomainListResponse.setRequestId(_ctx.stringValue("QueryCloseoutDomainListResponse.RequestId"));

		List<CloseoutData> data = new ArrayList<CloseoutData>();
		for (int i = 0; i < _ctx.lengthValue("QueryCloseoutDomainListResponse.Data.Length"); i++) {
			CloseoutData closeoutData = new CloseoutData();
			closeoutData.setS360Weight(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].S360Weight"));
			closeoutData.setSnatchTypeDesc(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].SnatchTypeDesc"));
			closeoutData.setBaiduAntiLink(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].BaiduAntiLink"));
			closeoutData.setExpireDate(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].ExpireDate"));
			closeoutData.setIsPremium(_ctx.booleanValue("QueryCloseoutDomainListResponse.Data["+ i +"].IsPremium"));
			closeoutData.setFreezeAmount(_ctx.doubleValue("QueryCloseoutDomainListResponse.Data["+ i +"].FreezeAmount"));
			closeoutData.setDomainLen(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].DomainLen"));
			closeoutData.setProductId(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].ProductId"));
			closeoutData.setShortName(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].ShortName"));
			closeoutData.setIcpStatus(_ctx.booleanValue("QueryCloseoutDomainListResponse.Data["+ i +"].IcpStatus"));
			closeoutData.setSeoAttributes(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].SeoAttributes"));
			closeoutData.setIcpNumber(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].IcpNumber"));
			closeoutData.setBaiduIndex(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].BaiduIndex"));
			closeoutData.setBaiduWeight(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].BaiduWeight"));
			closeoutData.setDomainType(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].DomainType"));
			closeoutData.setSougouAntiLink(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].SougouAntiLink"));
			closeoutData.setRegistrar(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].Registrar"));
			closeoutData.setPublishTime(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].PublishTime"));
			closeoutData.setAuctionEndTime(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].AuctionEndTime"));
			closeoutData.setSougouWeight(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].SougouWeight"));
			closeoutData.setTransferInPrice(_ctx.doubleValue("QueryCloseoutDomainListResponse.Data["+ i +"].TransferInPrice"));
			closeoutData.setDomainName(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].DomainName"));
			closeoutData.setRegDate(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].RegDate"));
			closeoutData.setPartnerTypes(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].PartnerTypes"));
			closeoutData.setSougouIndex(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].SougouIndex"));
			closeoutData.setWeight(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].Weight"));
			closeoutData.setBaiduExLink(_ctx.integerValue("QueryCloseoutDomainListResponse.Data["+ i +"].BaiduExLink"));
			closeoutData.setDeliveryTime(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].DeliveryTime"));
			closeoutData.setBookRemainingSeconds(_ctx.longValue("QueryCloseoutDomainListResponse.Data["+ i +"].BookRemainingSeconds"));
			closeoutData.setSnatchNo(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].SnatchNo"));
			closeoutData.setSuffix(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].Suffix"));
			closeoutData.setAuctionRemainingSeconds(_ctx.longValue("QueryCloseoutDomainListResponse.Data["+ i +"].AuctionRemainingSeconds"));
			closeoutData.setExtend(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].Extend"));
			closeoutData.setIntroduction(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].Introduction"));
			closeoutData.setPrice(_ctx.doubleValue("QueryCloseoutDomainListResponse.Data["+ i +"].Price"));
			closeoutData.setBookedPartners(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].BookedPartners"));
			closeoutData.setConstitute(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].Constitute"));
			closeoutData.setBookEndTime(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].BookEndTime"));
			closeoutData.setId(_ctx.longValue("QueryCloseoutDomainListResponse.Data["+ i +"].Id"));
			closeoutData.setCurrencyType(_ctx.stringValue("QueryCloseoutDomainListResponse.Data["+ i +"].CurrencyType"));
			closeoutData.setReserved(_ctx.booleanValue("QueryCloseoutDomainListResponse.Data["+ i +"].Reserved"));

			data.add(closeoutData);
		}
		queryCloseoutDomainListResponse.setData(data);
	 
	 	return queryCloseoutDomainListResponse;
	}
}