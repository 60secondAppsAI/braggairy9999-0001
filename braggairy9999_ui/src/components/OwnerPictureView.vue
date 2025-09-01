<template> 


    <div>
        <div class="row card-container">
            <div class="col owner-card" v-for="owner in owners" :key="owner.ownerId">
                <div class="owner-info">
                
                         <div class="owner-image">
                            <img :src="require('@/assets/a01.png')" alt="Owner image" class="owner-img" />
                        </div>

        		<div class="owner-name"><a :href="'#owner/' +  owner.ownerId"  target="_blank" class="owner-link">{{ owner.name }}</a></div>
		  	        		<div class="owner-detail">{{ owner.email }}</div>
	        		<div class="owner-detail">{{ owner.phoneNumber }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        owners: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.owner-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.owner-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.owner-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.owner-info {
    margin-top: 0px;
}

.owner-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.owner-details p {
    margin-top: 0px;
    text-align: left;
}

.owner-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.owner-image {
	height: 200px;

}

.owner-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
