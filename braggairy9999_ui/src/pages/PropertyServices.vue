<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <propertyService-table
            v-if="propertyServices && propertyServices.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:propertyServices="propertyServices"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-property-services="getAllPropertyServices"
             >

            </propertyService-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PropertyServiceTable from "@/components/PropertyServiceTable";
import PropertyServiceService from "../services/PropertyServiceService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PropertyServiceTable,
  },
  data() {
    return {
      propertyServices: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllPropertyServices(sortBy='propertyServiceId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PropertyServiceService.getAllPropertyServices(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.propertyServices.length) {
					this.propertyServices = response.data.propertyServices;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching propertyServices:", error);
        }
        
      } catch (error) {
        console.error("Error fetching propertyService details:", error);
      }
    },
  },
  mounted() {
    this.getAllPropertyServices();
  },
  created() {
    this.$root.$on('searchQueryForPropertyServicesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPropertyServices();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPropertyServices('propertyServiceId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
