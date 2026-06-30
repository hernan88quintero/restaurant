import {create} from 'zustand';import {api} from './api';
export type User={id:number;fullName:string;email:string;roles:string[];permissions:string[]};
type Auth={user:User|null;loading:boolean;login:(email:string,password:string)=>Promise<void>;load:()=>Promise<void>;logout:()=>void};
export const useAuth=create<Auth>(set=>({user:null,loading:true,login:async(email,password)=>{const {data}=await api.post('/auth/login',{email,password});localStorage.setItem('token',data.accessToken);set({user:data.user,loading:false})},load:async()=>{if(!localStorage.getItem('token'))return set({loading:false});try{const {data}=await api.get('/auth/me');set({user:data,loading:false})}catch{set({user:null,loading:false})}},logout:()=>{localStorage.removeItem('token');set({user:null})}}));
