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

import com.aliyuncs.domain.model.v20180208.QueryExportDomainExpireSnatchsResponse;
import com.aliyuncs.domain.model.v20180208.QueryExportDomainExpireSnatchsResponse.PartnerAuctionVo;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryExportDomainExpireSnatchsResponseUnmarshaller {

	public static QueryExportDomainExpireSnatchsResponse unmarshall(QueryExportDomainExpireSnatchsResponse queryExportDomainExpireSnatchsResponse, UnmarshallerContext _ctx) {
		
		queryExportDomainExpireSnatchsResponse.setRequestId(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.RequestId"));

		List<PartnerAuctionVo> data = new ArrayList<PartnerAuctionVo>();
		for (int i = 0; i < _ctx.lengthValue("QueryExportDomainExpireSnatchsResponse.Data.Length"); i++) {
			PartnerAuctionVo partnerAuctionVo = new PartnerAuctionVo();
			partnerAuctionVo.setS360Weight(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].S360Weight"));
			partnerAuctionVo.setSnatchTypeDesc(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SnatchTypeDesc"));
			partnerAuctionVo.setExpireDate(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].ExpireDate"));
			partnerAuctionVo.setBaiduAntiLink(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BaiduAntiLink"));
			partnerAuctionVo.setIsPremium(_ctx.booleanValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].IsPremium"));
			partnerAuctionVo.setFreezeAmount(_ctx.doubleValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].FreezeAmount"));
			partnerAuctionVo.setDomainLen(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].DomainLen"));
			partnerAuctionVo.setShortName(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].ShortName"));
			partnerAuctionVo.setProductId(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].ProductId"));
			partnerAuctionVo.setIcpStatus(_ctx.booleanValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].IcpStatus"));
			partnerAuctionVo.setSeoAttributes(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SeoAttributes"));
			partnerAuctionVo.setIcpNumber(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].IcpNumber"));
			partnerAuctionVo.setBookedNum(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BookedNum"));
			partnerAuctionVo.setBaiduIndex(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BaiduIndex"));
			partnerAuctionVo.setDomainType(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].DomainType"));
			partnerAuctionVo.setSougouAntiLink(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SougouAntiLink"));
			partnerAuctionVo.setBaiduWeight(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BaiduWeight"));
			partnerAuctionVo.setRenewPrice(_ctx.doubleValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].RenewPrice"));
			partnerAuctionVo.setRegistrar(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Registrar"));
			partnerAuctionVo.setPublishTime(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].PublishTime"));
			partnerAuctionVo.setAuctionEndTime(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].AuctionEndTime"));
			partnerAuctionVo.setRmbPrice(_ctx.doubleValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].RmbPrice"));
			partnerAuctionVo.setSougouWeight(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SougouWeight"));
			partnerAuctionVo.setDomainName(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].DomainName"));
			partnerAuctionVo.setRegDate(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].RegDate"));
			partnerAuctionVo.setPartnerTypes(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].PartnerTypes"));
			partnerAuctionVo.setEndDate(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].EndDate"));
			partnerAuctionVo.setWeight(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Weight"));
			partnerAuctionVo.setSougouIndex(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SougouIndex"));
			partnerAuctionVo.setBaiduExLink(_ctx.integerValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BaiduExLink"));
			partnerAuctionVo.setDeliveryTime(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].DeliveryTime"));
			partnerAuctionVo.setBookRemainingSeconds(_ctx.longValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BookRemainingSeconds"));
			partnerAuctionVo.setSnatchNo(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].SnatchNo"));
			partnerAuctionVo.setSuffix(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Suffix"));
			partnerAuctionVo.setDomainId(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].DomainId"));
			partnerAuctionVo.setAuctionRemainingSeconds(_ctx.longValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].AuctionRemainingSeconds"));
			partnerAuctionVo.setPrice(_ctx.doubleValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Price"));
			partnerAuctionVo.setExtend(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Extend"));
			partnerAuctionVo.setIntroduction(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Introduction"));
			partnerAuctionVo.setConstitute(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Constitute"));
			partnerAuctionVo.setBookedPartners(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BookedPartners"));
			partnerAuctionVo.setBookEndTime(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].BookEndTime"));
			partnerAuctionVo.setCurrencyType(_ctx.stringValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].CurrencyType"));
			partnerAuctionVo.setReserved(_ctx.booleanValue("QueryExportDomainExpireSnatchsResponse.Data["+ i +"].Reserved"));

			data.add(partnerAuctionVo);
		}
		queryExportDomainExpireSnatchsResponse.setData(data);
	 
	 	return queryExportDomainExpireSnatchsResponse;
	}
}