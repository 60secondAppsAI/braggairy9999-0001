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
            <resolution-table
            v-if="resolutions && resolutions.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:resolutions="resolutions"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-resolutions="getAllResolutions"
             >

            </resolution-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ResolutionTable from "@/components/ResolutionTable";
import ResolutionService from "../services/ResolutionService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ResolutionTable,
  },
  data() {
    return {
      resolutions: [],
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
    async getAllResolutions(sortBy='resolutionId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ResolutionService.getAllResolutions(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.resolutions.length) {
					this.resolutions = response.data.resolutions;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching resolutions:", error);
        }
        
      } catch (error) {
        console.error("Error fetching resolution details:", error);
      }
    },
  },
  mounted() {
    this.getAllResolutions();
  },
  created() {
    this.$root.$on('searchQueryForResolutionsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllResolutions();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllResolutions('resolutionId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
